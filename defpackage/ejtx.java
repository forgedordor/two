package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejtx implements Parcelable {
    public static final Parcelable.Creator<ejtx> CREATOR = new ejtv();
    public final int a;
    public final Object b;
    public ListenableFuture c;
    private ejtw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejtx(int i, Object obj, ListenableFuture listenableFuture) {
        this.a = i;
        this.b = obj;
        this.c = listenableFuture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        ejtw ejtwVar = this.d;
        if (ejtwVar == null || !c()) {
            return;
        }
        try {
            final Object objQ = eork.q(this.c);
            final ejtt ejttVar = (ejtt) ejtwVar;
            ((ejtt) ejtwVar).c(this, new Runnable() { // from class: ejto
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    ejtt ejttVar2 = ejttVar;
                    cvx cvxVar = ejttVar2.a;
                    final ejtx ejtxVar = this;
                    final ejtf ejtfVar = (ejtf) cvy.a(cvxVar, ejtxVar.a);
                    final Object obj = objQ;
                    ejttVar2.a(new Runnable() { // from class: ejtl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            ejtfVar.b(ejtxVar.b, obj);
                        }
                    });
                }
            });
        } catch (Error e) {
            e = e;
            ejtwVar.b(this, e);
        } catch (RuntimeException e2) {
            e = e2;
            ejtwVar.b(this, e);
        } catch (ExecutionException e3) {
            ejtwVar.b(this, e3.getCause());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(ejtw ejtwVar) {
        this.d = ejtwVar;
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean c() {
        return this.c.isDone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str;
        Object obj = this.b;
        if (obj != null) {
            str = "input=" + obj.getClass().getName() + ";";
        } else {
            str = "";
        }
        return "ParcelableFuture(" + str + "future=" + String.valueOf(this.c) + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeToParcel(Parcel parcel, int i) {
        Throwable e;
        Throwable ejubVar;
        int i2;
        Object objQ;
        parcel.writeInt(this.a);
        Object obj = null;
        if (c()) {
            try {
                objQ = eork.q(this.c);
                i2 = 1;
                ejubVar = null;
            } catch (Error e2) {
                e = e2;
                ejubVar = e;
                i2 = 2;
                objQ = null;
                int iDataPosition = parcel.dataPosition();
                parcel.writeValue(this.b);
                obj = objQ;
                int iDataPosition2 = parcel.dataPosition();
                parcel.writeInt(i2);
                if (i2 == 0) {
                }
            } catch (RuntimeException e3) {
                e = e3;
                ejubVar = e;
                i2 = 2;
                objQ = null;
                int iDataPosition3 = parcel.dataPosition();
                parcel.writeValue(this.b);
                obj = objQ;
                int iDataPosition22 = parcel.dataPosition();
                parcel.writeInt(i2);
                if (i2 == 0) {
                }
            } catch (ExecutionException e4) {
                e = e4.getCause();
                ejubVar = e;
                i2 = 2;
                objQ = null;
                int iDataPosition32 = parcel.dataPosition();
                parcel.writeValue(this.b);
                obj = objQ;
                int iDataPosition222 = parcel.dataPosition();
                parcel.writeInt(i2);
                if (i2 == 0) {
                }
            }
        } else {
            i2 = 0;
            objQ = null;
            ejubVar = null;
        }
        int iDataPosition322 = parcel.dataPosition();
        try {
            parcel.writeValue(this.b);
            obj = objQ;
        } catch (RuntimeException e5) {
            parcel.setDataPosition(iDataPosition322);
            parcel.writeValue(null);
            ejubVar = new ejub("Parceling failed for type and will be dropped: " + String.valueOf(this.b.getClass()) + "; " + e5.getMessage());
            i2 = 2;
        }
        int iDataPosition2222 = parcel.dataPosition();
        try {
            parcel.writeInt(i2);
            if (i2 == 0) {
                if (i2 != 1) {
                    parcel.writeValue(ejubVar);
                } else {
                    parcel.writeValue(obj);
                }
            }
        } catch (RuntimeException e6) {
            parcel.setDataPosition(iDataPosition2222);
            ejub ejubVar2 = new ejub("Parceling failed for result and will be dropped: ".concat(String.valueOf(e6.getMessage())));
            parcel.writeInt(2);
            parcel.writeValue(ejubVar2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ejtx(Parcel parcel) {
        ClassLoader classLoader = getClass().getClassLoader();
        this.a = parcel.readInt();
        this.b = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            this.c = eork.h(new ejub("ParcelableFuture was Parceled before the Future completed."));
        } else if (i == 1) {
            this.c = eork.i(parcel.readValue(classLoader));
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(a.g(i, "Unknown result type: "));
            }
            this.c = eork.h((Throwable) parcel.readValue(classLoader));
        }
        a();
    }
}
