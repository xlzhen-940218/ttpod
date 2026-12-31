package com.sds.android.ttpod.framework.base;

/* renamed from: com.sds.android.ttpod.framework.base.d */
/* loaded from: classes.dex */
public class CommonResult<ResultObj, ResultType> {

    /* renamed from: a */
    private ErrCode errCode;

    /* renamed from: b */
    private String message;

    /* renamed from: c */
    private ResultType resultType;

    /* renamed from: d */
    private ResultObj resultObj;

    public CommonResult(ErrCode errCode) {
        this.errCode = errCode;
    }

    public CommonResult(ErrCode errCode, String str) {
        this.errCode = errCode;
        this.message = str;
    }

    public CommonResult(ErrCode errCode, String str, ResultObj resultobj) {
        this.errCode = errCode;
        this.message = str;
        this.resultObj = resultobj;
    }

    public CommonResult(ErrCode errCode, String str, ResultObj resultobj, ResultType resulttype) {
        this.errCode = errCode;
        this.message = str;
        this.resultType = resulttype;
        this.resultObj = resultobj;
    }

    /* renamed from: a */
    public ErrCode getErrCode() {
        return this.errCode;
    }

    /* renamed from: b */
    public String getMessage() {
        return this.message;
    }

    /* renamed from: c */
    public ResultType getResultType() {
        if (this.resultType == null) {
            return null;
        }
        return this.resultType;
    }

    /* renamed from: d */
    public ResultObj getResultObj() {
        if (this.resultObj == null) {
            return null;
        }
        return this.resultObj;
    }

    public String toString() {
        return "ErrCode:" + this.errCode + ", ErrMessage:" + this.message + ", ResultObj:" + this.resultObj + (this.resultObj != null ? "(" + this.resultObj.getClass() + ")" : "");
    }
}
