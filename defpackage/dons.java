package defpackage;

import android.widget.ImageView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dons {
    public final dofn a;
    public final ImageView.ScaleType b;
    public final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public dons() {
        this((dofn) null, (ImageView.ScaleType) (0 == true ? 1 : 0), 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dons)) {
            return false;
        }
        dons donsVar = (dons) obj;
        return fdbq.f(this.a, donsVar.a) && this.b == donsVar.b && this.c == donsVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dofn dofnVar = this.a;
        int iHashCode = dofnVar == null ? 0 : dofnVar.hashCode();
        ImageView.ScaleType scaleType = this.b;
        return (((iHashCode * 31) + (scaleType != null ? scaleType.hashCode() : 0)) * 31) + (true != this.c ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MediaViewHolderConfiguration(aspectRatio=" + this.a + ", scaleType=" + this.b + ", getCoordinatesOnLongPress=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dons(dofn dofnVar, ImageView.ScaleType scaleType, boolean z) {
        this.a = dofnVar;
        this.b = scaleType;
        this.c = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CONSTRUCTOR 
      (wrap:dofn:?: TERNARY null = ((1 int) == (wrap:int:0x0007: ARITH (r4v0 int) & (1 int) A[WRAPPED])) ? (null dofn) : (r2v0 dofn))
      (wrap:android.widget.ImageView$ScaleType:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:android.widget.ImageView$ScaleType:0x0004: SGET  A[WRAPPED] (LINE:3) android.widget.ImageView.ScaleType.CENTER_CROP android.widget.ImageView$ScaleType) : (r3v0 android.widget.ImageView$ScaleType))
      false
     A[MD:(dofn, android.widget.ImageView$ScaleType, boolean):void (m)] (LINE:3) call: dons.<init>(dofn, android.widget.ImageView$ScaleType, boolean):void type: THIS */
    public /* synthetic */ dons(dofn dofnVar, ImageView.ScaleType scaleType, int i) {
        this(1 == (i & 1) ? null : dofnVar, (i & 2) != 0 ? ImageView.ScaleType.CENTER_CROP : scaleType, false);
    }
}
