package defpackage;

import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmyw implements dpxp {
    public static final fctc a = fctd.a(new fdae() { // from class: dmyv
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = dmyw.a;
            dohf dohfVar = dohm.b;
            List listA = dogr.a();
            fctc fctcVar2 = dojm.b;
            return fcva.ah(listA, doir.a());
        }
    });
    public final Integer b;
    public final int c;
    public final dnbx d;
    public final dmiv e;
    public final fctc f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmyw() {
        this((dnbx) null, (dmiv) null, (fctc) null, false, false, false, false, 1023);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dmyw)) {
            return false;
        }
        dmyw dmywVar = (dmyw) obj;
        Integer num = dmywVar.b;
        if (!fdbq.f(null, null) || this.c != dmywVar.c || !fdbq.f(this.d, dmywVar.d) || !fdbq.f(this.e, dmywVar.e) || !fdbq.f(this.f, dmywVar.f) || this.g != dmywVar.g) {
            return false;
        }
        boolean z = dmywVar.h;
        return this.i == dmywVar.i && this.j == dmywVar.j && this.k == dmywVar.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.c * 31) + this.d.hashCode();
        dmiv dmivVar = this.e;
        return (((((((((((((iHashCode * 31) + (dmivVar == null ? 0 : dmivVar.hashCode())) * 31) + this.f.hashCode()) * 31) + dmyu.a(this.g)) * 31) + dmyu.a(false)) * 31) + dmyu.a(this.i)) * 31) + dmyu.a(this.j)) * 31) + dmyu.a(this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CameraGalleryConfiguration(columnMaxCount=null, columnMinWidth=" + this.c + ", systemContentPicker=" + this.d + ", camera=" + this.e + ", supportedFormats=" + this.f + ", expandToMaxHeightUponHeaderAppearance=" + this.g + ", autoScrollToTopOnRefresh=false, observeDraftAttachmentsController=" + this.i + ", requireFullVisibleRowsInScrollCalculation=" + this.j + ", skipGalleryInvalidationDuringLayout=" + this.k + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dmyw(int i, dnbx dnbxVar, dmiv dmivVar, fctc fctcVar, boolean z, boolean z2, boolean z3, boolean z4) {
        dnbxVar.getClass();
        fctcVar.getClass();
        this.b = null;
        this.c = i;
        this.d = dnbxVar;
        this.e = dmivVar;
        this.f = fctcVar;
        this.g = z;
        this.h = false;
        this.i = z2;
        this.j = z3;
        this.k = z4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x004f: CONSTRUCTOR 
      (wrap:int:?: TERNARY null = ((wrap:int:0x001e: ARITH (r20v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0025: SGET  A[WRAPPED] com.google.android.apps.messaging.R.dimen.gallery_item_min_width int) : (0 int))
      (wrap:dnbx:0x000e: TERNARY null = ((wrap:int:0x0002: ARITH (r20v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:dnbx:0x000b: CONSTRUCTOR false, false, (15 int) A[MD:(boolean, boolean, int):void (m), WRAPPED] (LINE:3) call: dnbx.<init>(boolean, boolean, int):void type: CONSTRUCTOR) : (r13v0 dnbx))
      (wrap:dmiv:0x0014: TERNARY null = ((wrap:int:0x000f: ARITH (r20v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null dmiv) : (r14v0 dmiv))
      (wrap:fctc:?: TERNARY null = ((wrap:int:0x0015: ARITH (r20v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x001b: SGET  A[WRAPPED] dmyw.a fctc) : (r15v0 fctc))
      (wrap:boolean:0x0030: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0028: ARITH (r20v0 int) & (32 int) A[WRAPPED]) == (0 int)) ? true : false) & (r16v0 boolean) A[WRAPPED])
      (wrap:boolean:0x003a: ARITH (wrap:boolean:NOT 
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0032: ARITH (r20v0 int) & (128 int) A[WRAPPED]) == (0 int)) ? true : false)
     A[WRAPPED]) | (r17v0 boolean) A[WRAPPED])
      (wrap:boolean:0x0044: ARITH (wrap:boolean:NOT 
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x003c: ARITH (r20v0 int) & (256 int) A[WRAPPED]) == (0 int)) ? true : false)
     A[WRAPPED]) | (r18v0 boolean) A[WRAPPED])
      (wrap:boolean:0x004c: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0046: ARITH (r20v0 int) & (512 int) A[WRAPPED]) == (0 int)) ? true : false) & (r19v0 boolean) A[WRAPPED])
     A[MD:(int, dnbx, dmiv, fctc, boolean, boolean, boolean, boolean):void (m)] (LINE:4) call: dmyw.<init>(int, dnbx, dmiv, fctc, boolean, boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ dmyw(dnbx dnbxVar, dmiv dmivVar, fctc fctcVar, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this((i & 2) != 0 ? R.dimen.gallery_item_min_width : 0, (i & 4) != 0 ? new dnbx(false, false, 15) : dnbxVar, (i & 8) != 0 ? null : dmivVar, (i & 16) != 0 ? a : fctcVar, ((i & 32) == 0) & z, (!((i & 128) == 0)) | z2, (!((i & 256) == 0)) | z3, ((i & 512) == 0) & z4);
    }
}
