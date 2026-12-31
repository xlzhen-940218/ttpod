package com.p021c.p022a;
import com.google.gson.annotations.SerializedName;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.c.a.a */
/* loaded from: classes.dex */
public interface RemoteSSO extends IInterface {
    /* renamed from: a */
    String buildText2() throws RemoteException;

    /* renamed from: b */
    String buildText() throws RemoteException;

    /* compiled from: RemoteSSO.java */
    /* renamed from: com.c.a.a$a */
    /* loaded from: classes.dex */
    public static abstract class CustomBinder extends Binder implements RemoteSSO {
        /* renamed from: a */
        public static RemoteSSO getRemoteSSO(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.sina.sso.RemoteSSO");
            if (queryLocalInterface != null && (queryLocalInterface instanceof RemoteSSO)) {
                return (RemoteSSO) queryLocalInterface;
            }
            return new ItemHolder(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.sina.sso.RemoteSSO");
                    String a = buildText2();
                    parcel2.writeNoException();
                    parcel2.writeString(a);
                    return true;
                case 2:
                    parcel.enforceInterface("com.sina.sso.RemoteSSO");
                    String b = buildText();
                    parcel2.writeNoException();
                    parcel2.writeString(b);
                    return true;
                case 1598968902:
                    parcel2.writeString("com.sina.sso.RemoteSSO");
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* compiled from: RemoteSSO.java */
        /* renamed from: com.c.a.a$a$a */
        /* loaded from: classes.dex */
        private static class ItemHolder implements RemoteSSO {

            /* renamed from: a */
            private IBinder iBinder;

            ItemHolder(IBinder iBinder) {
                this.iBinder = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.iBinder;
            }

            @Override // com.p021c.p022a.RemoteSSO
            /* renamed from: a */
            public String buildText2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sina.sso.RemoteSSO");
                    this.iBinder.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.p021c.p022a.RemoteSSO
            /* renamed from: b */
            public String buildText() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.sina.sso.RemoteSSO");
                    this.iBinder.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
