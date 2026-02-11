package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpyz implements Parcelable {
    public static final Parcelable.Creator<dpyz> CREATOR = new dpyy();
    public final dpxe a;
    public final dpxp b;
    public final fdap c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpyz(dpxe dpxeVar, dpxp dpxpVar, fdap fdapVar) {
        dpxeVar.getClass();
        fdapVar.getClass();
        this.a = dpxeVar;
        this.b = dpxpVar;
        this.c = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ dpyz a(dpyz dpyzVar, dpxp dpxpVar, fdap fdapVar, int i) {
        dpxe dpxeVar = (i & 1) != 0 ? dpyzVar.a : null;
        if ((i & 2) != 0) {
            dpxpVar = dpyzVar.b;
        }
        dpxeVar.getClass();
        return new dpyz(dpxeVar, dpxpVar, fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpyz)) {
            return false;
        }
        dpyz dpyzVar = (dpyz) obj;
        return this.a == dpyzVar.a && fdbq.f(this.b, dpyzVar.b) && fdbq.f(this.c, dpyzVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dpxp dpxpVar = this.b;
        return ((iHashCode + (dpxpVar == null ? 0 : dpxpVar.hashCode())) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "HugoScreenDisplay(category=" + this.a + ", configuration=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a.name());
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000a: CONSTRUCTOR 
      (r1v0 dpxe)
      (wrap:dpxp:?: CAST (dpxp) (null dpxp))
      (wrap:fdap:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:fdap:0x0006: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: dpyx.<init>():void type: CONSTRUCTOR) : (r2v0 fdap))
     A[MD:(dpxe, dpxp, fdap):void (m)] (LINE:2) call: dpyz.<init>(dpxe, dpxp, fdap):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dpyz(dpxe dpxeVar, fdap fdapVar, int i) {
        this(dpxeVar, (dpxp) null, (i & 4) != 0 ? new fdap() { // from class: dpyx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((Context) obj).getClass();
                return 0;
            }
        } : fdapVar);
    }
}
