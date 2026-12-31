package com.sds.android.sdk.lib.request;

import android.os.AsyncTask;
import java.lang.reflect.Method;
import java.util.HashMap;

public class AsyncRequestTask {

    private HashMap<Integer, RequestAsyncTask> runningTasks = new HashMap<>();

    public <R extends BaseResult> void execute(Request<R> request, RequestCallback<R> requestCallback, Object... params) {
        executeWithId(request.hashCode(), request, requestCallback, params);
    }

    public <R extends BaseResult> void executeWithId(int taskId, Request<R> request, RequestCallback<R> requestCallback, Object... params) {
        R result;
        try {
            this.runningTasks.put(Integer.valueOf(taskId), startTask(this.runningTasks.get(Integer.valueOf(taskId)), new RequestAsyncTask<>(request, requestCallback), params));
        } catch (NoClassDefFoundError e) {
            if (requestCallback != null && (result = request.newResultInstance()) != null) {
                result.setCode(-3);
                result.setMessage(e.toString());
                requestCallback.onRequestFailure(result);
            }
        }
    }

    private <R extends BaseResult> RequestAsyncTask<R> startTask(RequestAsyncTask previousTask, RequestAsyncTask<R> newTask, Object... params) {
        if (previousTask != null) {
            previousTask.cancel(true);
        }
        newTask.execute(params);
        return newTask;
    }

    private class RequestAsyncTask<R extends BaseResult> extends AsyncTask<Object, Object, R> {

        private final Request<R> request;

        private final RequestCallback<R> callback;

        @Override
        protected void onPostExecute(R result) {
            handleResult(result);
        }

        RequestAsyncTask(Request<R> request, RequestCallback<R> callback) {
            this.request = request;
            this.callback = callback;
        }

        protected void handleResult(R result) {
            AsyncRequestTask.this.runningTasks.remove(Integer.valueOf(this.request.hashCode()));
            if (this.callback != null) {
                if (result != null && result.getCode() == 1) {
                    Class<?> hookClass = this.request.getResultHookClass();
                    if (hookClass != null) {
                        invokeResultHook(hookClass, result);
                    }
                    this.callback.onRequestSuccess(result);
                    return;
                }
                if (result == null) {
                    result = this.request.newResultInstance();
                    if (result != null) {
                        result.setCode(0);
                        result.setMessage("error");
                    } else {
                        return;
                    }
                }
                checkAccessTokenInvalid(result);
                this.callback.onRequestFailure(result);
            }
        }

        private void checkAccessTokenInvalid(R result) {
            if (result.getCode() == 30305 || result.getCode() == 30301) {
                try {
                    Class<?> cls = Class.forName("com.sds.android.ttpod.activities.main.MainActivity");
                    cls.getMethod("handleAccessTokenInvalid", new Class[0]).invoke(cls, new Object[0]);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        private void invokeResultHook(Class<?> hookClass, R result) {
            try {
                for (Method method : hookClass.getDeclaredMethods()) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1 && parameterTypes[0] == BaseResult.class) {
                        method.setAccessible(true);
                        method.invoke(null, result);
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override
        public R doInBackground(Object... params) {
            if (params == null || params.length <= 0) {
                return this.request.execute();
            }
            return null;
        }
    }
}
