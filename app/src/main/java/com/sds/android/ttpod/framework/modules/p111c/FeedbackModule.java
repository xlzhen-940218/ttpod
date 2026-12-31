package com.sds.android.ttpod.framework.modules.p111c;

import com.sds.android.cloudapi.ttpod.data.FeedbackItem;
import com.sds.android.cloudapi.ttpod.data.FeedbackMessage;
import com.sds.android.cloudapi.ttpod.api.FeedbackAPI;
import com.sds.android.cloudapi.ttpod.feedback.GetFeedbackMessageResult;
import com.sds.android.cloudapi.ttpod.feedback.GetFeedbackResult;
import com.sds.android.cloudapi.ttpod.feedback.PostFeedbackMessageResult;
import com.sds.android.cloudapi.ttpod.feedback.PostFeedbackResult;
import com.sds.android.sdk.lib.p060b.RequestRest;
import com.sds.android.sdk.lib.p065e.TaskScheduler;
import com.sds.android.sdk.lib.util.EnvironmentUtils;
import com.sds.android.sdk.lib.util.ReflectUtils;
import com.sds.android.ttpod.framework.base.BaseModule;
import com.sds.android.ttpod.framework.base.p108a.Command;
import com.sds.android.ttpod.framework.base.p108a.CommandCenter;
import com.sds.android.ttpod.framework.modules.CommandID;
import com.sds.android.ttpod.framework.modules.ModuleID;
import com.sds.android.ttpod.framework.storage.environment.Preferences;
import com.sds.android.ttpod.framework.storage.p133a.Cache;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.sds.android.ttpod.framework.modules.c.a */
/* loaded from: classes.dex */
public class FeedbackModule extends BaseModule {

    /* renamed from: a */
    private boolean isEnabled6;

    /* renamed from: b */
    private boolean isEnabled7;

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    /* renamed from: id */
    protected ModuleID id() {
        return ModuleID.FEEDBACK;
    }

    @Override // com.sds.android.ttpod.framework.base.BaseModule
    protected void onLoadCommandMap(Map<CommandID, Method> map) throws NoSuchMethodException {
        Class<?> cls = getClass();
        map.put(CommandID.PROPOSAL_FEEDBACK, ReflectUtils.loadMethod(cls, "proposalFeedback", FeedbackItem.class));
        map.put(CommandID.REQUEST_FEEDBACK_LIST, ReflectUtils.loadMethod(cls, "requestFeedbackList", Long.class, Integer.class));
        map.put(CommandID.REQUEST_FEEDBACK_MESSAGES, ReflectUtils.loadMethod(cls, "requestFeedbackMessages", String.class, Long.class, Boolean.class));
        map.put(CommandID.SEND_FEEDBACK_MESSAGE, ReflectUtils.loadMethod(cls, "sendFeedbackMessage", FeedbackMessage.class));
        map.put(CommandID.REQUEST_NEW_REPLYIED_FEEDBACKS, ReflectUtils.loadMethod(cls, "requestNewRepliedFeedbacks", Long.class));
    }

    public void proposalFeedback(final FeedbackItem feedbackItem) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                PostFeedbackResult postFeedbackResult = new PostFeedbackResult(FeedbackAPI.createFeedbackThread(feedbackItem.getProposalContent(), EnvironmentUtils.DeviceConfig.getIPAddress(), feedbackItem.getContactWay()).execute());
                FeedbackItem feedbackItem2 = null;
                if (postFeedbackResult.isConnected()) {
                    String getLocation = postFeedbackResult.getLocation();
                    String substring = getLocation.substring(getLocation.lastIndexOf(47) + 1);
                    feedbackItem2 = FeedbackAPI.getFeedbackThread(substring);
                    if (feedbackItem2 == null) {
                        feedbackItem2 = feedbackItem;
                        feedbackItem2.setId(substring);
                        feedbackItem2.setLastUpdated(System.currentTimeMillis());
                    }
                    Map<String, FeedbackItem> getFeedback = Cache.getInstance().getFeedback();
                    getFeedback.put(substring, feedbackItem2);
                    Cache.getInstance().setFeedback(getFeedback);
                }
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.PROPOSAL_FEEDBACK_FINISH, postFeedbackResult, feedbackItem2), ModuleID.FEEDBACK);
            }
        });
    }

    public void requestFeedbackList(final Long l, Integer num) {
        if (!this.isEnabled6) {
            this.isEnabled6 = true;
            TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.c.a.2
                @Override // java.lang.Runnable
                public void run() {
                    RequestRest getFeedbackThreads = FeedbackAPI.getFeedbackThreads(l, null);
                    long currentTimeMillis = System.currentTimeMillis();
                    GetFeedbackResult getFeedbackResult = new GetFeedbackResult(getFeedbackThreads.execute());
                    ArrayList arrayList = new ArrayList();
                    if (getFeedbackResult.isConnected() && getFeedbackResult.getContent() != null) {
                        ArrayList<FeedbackItem> mo8674a = getFeedbackResult.getData();
                        if (mo8674a.size() > 0) {
                            long lastUpdated = mo8674a.get(0).getLastUpdated();
                            Iterator<FeedbackItem> it = mo8674a.iterator();
                            while (true) {
                                currentTimeMillis = lastUpdated;
                                if (!it.hasNext()) {
                                    break;
                                }
                                FeedbackItem next = it.next();
                                lastUpdated = currentTimeMillis < next.getLastUpdated() ? next.getLastUpdated() : currentTimeMillis;
                            }
                        }
                        Preferences.setFeedbackLastUpdateTime(currentTimeMillis);
                        FeedbackModule.this.saveFeedbackItems((List<FeedbackItem>) mo8674a, false);
                        arrayList = new ArrayList(Cache.getInstance().getFeedback().values());
                    }
                    CommandCenter.getInstance().executeOnModule(new Command(CommandID.REQUEST_FEEDBACK_LIST_FINISH, getFeedbackResult, arrayList, Boolean.valueOf(FeedbackModule.this.isEnabled7)), ModuleID.FEEDBACK);
                    FeedbackModule.this.isEnabled6 = false;
                    FeedbackModule.this.isEnabled7 = false;
                }
            });
        }
    }

    public void requestFeedbackMessages(final String str, final Long l, Boolean bool) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.c.a.3
            @Override // java.lang.Runnable
            public void run() {
                GetFeedbackMessageResult getFeedbackMessageResult = new GetFeedbackMessageResult(FeedbackAPI.getThreadMessages(str, l, (String) null).execute());
                ArrayList<FeedbackMessage> arrayList = new ArrayList<>();
                if (getFeedbackMessageResult.isConnected() && getFeedbackMessageResult.getContent() != null) {
                    arrayList = getFeedbackMessageResult.getData();
                    Collections.sort(arrayList, new Comparator<FeedbackMessage>() { // from class: com.sds.android.ttpod.framework.modules.c.a.3.1
                        @Override // java.util.Comparator
                        /* renamed from: a */
                        public int compare(FeedbackMessage feedbackMessage, FeedbackMessage feedbackMessage2) {
                            return compareTimestamp(feedbackMessage.getTimestamp(), feedbackMessage2.getTimestamp());
                        }

                        /* renamed from: a */
                        private int compareTimestamp(long j, long j2) {
                            if (j > j2) {
                                return 1;
                            }
                            if (j == j2) {
                                return 0;
                            }
                            return -1;
                        }
                    });
                }
                CommandCenter m4607a = CommandCenter.getInstance();
                CommandID commandID = CommandID.REQUEST_FEEDBACK_MESSAGES_FINISH;
                Object[] objArr = new Object[3];
                objArr[0] = getFeedbackMessageResult;
                objArr[1] = arrayList;
                objArr[2] = Boolean.valueOf(l != null);
                m4607a.executeOnModule(new Command(commandID, objArr), ModuleID.FEEDBACK);
            }
        });
    }

    public void sendFeedbackMessage(final FeedbackMessage feedbackMessage) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.c.a.4
            @Override // java.lang.Runnable
            public void run() {
                PostFeedbackMessageResult postFeedbackMessageResult = new PostFeedbackMessageResult(FeedbackAPI.sendThreadMessage(feedbackMessage.getThreadId(), feedbackMessage.getType(), feedbackMessage.getContent()).execute());
                feedbackMessage.setMsgSource(0);
                feedbackMessage.setTimestamp(System.currentTimeMillis());
                Map<String, FeedbackItem> getFeedback = Cache.getInstance().getFeedback();
                getFeedback.get(feedbackMessage.getThreadId()).setLastUpdated(feedbackMessage.getTimestamp());
                Cache.getInstance().setFeedback(getFeedback);
                CommandCenter.getInstance().executeOnModule(new Command(CommandID.SEND_FEEDBACK_MESSAGE_FINISH, postFeedbackMessageResult, feedbackMessage), ModuleID.FEEDBACK);
            }
        });
    }

    public void requestNewRepliedFeedbacks(final Long l) {
        TaskScheduler.start(new Runnable() { // from class: com.sds.android.ttpod.framework.modules.c.a.5
            @Override // java.lang.Runnable
            public void run() {
                GetFeedbackResult getFeedbackResult = new GetFeedbackResult(FeedbackAPI.getFeedbackThreadsBySource(l).execute());
                if (getFeedbackResult.isConnected()) {
                    ArrayList<FeedbackItem> mo8674a = getFeedbackResult.getData();
                    if (mo8674a.size() != 0) {
                        FeedbackModule.this.saveFeedbackItems((List<FeedbackItem>) mo8674a, true);
                        CommandCenter.getInstance().executeOnModule(new Command(CommandID.NEW_REPLYIED_FEEDBACKS_RECEIVED, mo8674a), ModuleID.FEEDBACK);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void saveFeedbackItems(List<FeedbackItem> list, boolean z) {
        Map<String, FeedbackItem> getFeedback = Cache.getInstance().getFeedback();
        HashMap hashMap = getFeedback == null ? new HashMap() : (HashMap) getFeedback;
        for (FeedbackItem feedbackItem : list) {
            FeedbackItem feedbackItem2 = (FeedbackItem) hashMap.get(feedbackItem.getId());
            if (feedbackItem2 == null || feedbackItem.getLastUpdated() > feedbackItem2.getLastUpdated()) {
                this.isEnabled7 = true;
                if (z) {
                    feedbackItem.setUnread(true);
                }
            }
            hashMap.put(feedbackItem.getId(), feedbackItem);
        }
        Cache.getInstance().setFeedback(hashMap);
    }
}
