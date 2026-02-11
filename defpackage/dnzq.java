package defpackage;

import android.graphics.Bitmap;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnzq extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ dnzt e;
    final /* synthetic */ dmmx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnzq(dnzt dnztVar, dmmx dmmxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = dnztVar;
        this.f = dmmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnzq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x00a5 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
    
        if (r13 != r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6 A[PHI: r1 r4 r5
      0x00c6: PHI (r1v2 java.lang.Object) = (r1v14 java.lang.Object), (r1v15 java.lang.Object) binds: [B:24:0x00a7, B:15:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r4v2 java.lang.Object) = (r4v3 java.lang.Object), (r4v4 java.lang.Object) binds: [B:24:0x00a7, B:15:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r5v1 java.lang.Object) = (r5v2 java.lang.Object), (r5v3 java.lang.Object) binds: [B:24:0x00a7, B:15:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0119  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [j$.time.temporal.Temporal, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x013f -> B:10:0x004b). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objDividedBy;
        Object fdcgVar;
        Object obj2;
        Duration durationBetween;
        ?? r1;
        Bitmap bitmap;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            objDividedBy = eoob.g(1).dividedBy(10L);
            objDividedBy.getClass();
            fdcgVar = new fdcg();
            Object objA = this.e.c.a();
            objA.getClass();
            obj3 = objA;
        } else {
            if (i == 1) {
                Object obj4 = this.c;
                fdcgVar = this.b;
                objDividedBy = this.a;
                fctl.b(obj);
                r1 = obj4;
                bitmap = (Bitmap) obj;
                obj2 = r1;
                if (bitmap == null) {
                    dnzt dnztVar = this.e;
                    Duration durationBetween2 = Duration.between(r1, dnztVar.c.a());
                    durationBetween2.getClass();
                    dnzm dnzmVar = new dnzm(durationBetween2, bitmap);
                    this.a = objDividedBy;
                    this.b = fdcgVar;
                    this.c = r1;
                    this.d = 2;
                    dnzl dnzlVar = dnztVar.d;
                    if (!dnzlVar.b()) {
                        throw new IllegalStateException("Cannot add frames while stopped.");
                    }
                    fdoa fdoaVar = dnzlVar.d;
                    if (fdoaVar == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    Object objA2 = fdoaVar.a(dnzmVar, this);
                    if (objA2 != fcylVar) {
                        objA2 = fctx.a;
                    }
                } else {
                    Instant instantA = this.e.c.a();
                    fdcg fdcgVar2 = (fdcg) fdcgVar;
                    int i2 = fdcgVar2.a;
                    objDividedBy.getClass();
                    Duration durationMultipliedBy = ((Duration) objDividedBy).multipliedBy(i2);
                    durationMultipliedBy.getClass();
                    durationBetween = Duration.between(instantA, ((Instant) obj2).plus(durationMultipliedBy));
                    durationBetween.getClass();
                    if (durationBetween.isNegative()) {
                    }
                    this.a = objDividedBy;
                    this.b = fdcgVar;
                    this.c = obj2;
                    this.d = 3;
                    obj3 = obj2;
                    if (febp.a(durationBetween, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 2) {
                r1 = this.c;
                fdcgVar = this.b;
                objDividedBy = this.a;
                fctl.b(obj);
                fdcg fdcgVar3 = (fdcg) fdcgVar;
                int i3 = fdcgVar3.a;
                fdcgVar3.a = i3 + 1;
                new Integer(i3);
                obj2 = r1;
                Instant instantA2 = this.e.c.a();
                fdcg fdcgVar22 = (fdcg) fdcgVar;
                int i22 = fdcgVar22.a;
                objDividedBy.getClass();
                Duration durationMultipliedBy2 = ((Duration) objDividedBy).multipliedBy(i22);
                durationMultipliedBy2.getClass();
                durationBetween = Duration.between(instantA2, ((Instant) obj2).plus(durationMultipliedBy2));
                durationBetween.getClass();
                if (durationBetween.isNegative()) {
                    ((ekrd) dnzt.a.g().h("com/google/android/libraries/compose/gif/encoder/GifRecorder$createBitmapJob$1", "invokeSuspend", 104, "GifRecorder.kt")).y("GIF recording has %d ms remaining for frame %d", durationBetween.toMillis(), fdcgVar22.a);
                } else {
                    ((ekrd) dnzt.a.e().h("com/google/android/libraries/compose/gif/encoder/GifRecorder$createBitmapJob$1", "invokeSuspend", 96, "GifRecorder.kt")).y("GIF recording lagging by %d ms for frame %d.", Math.abs(durationBetween.toMillis()), fdcgVar22.a);
                }
                this.a = objDividedBy;
                this.b = fdcgVar;
                this.c = obj2;
                this.d = 3;
                obj3 = obj2;
                if (febp.a(durationBetween, this) != fcylVar) {
                }
                return fcylVar;
            }
            Object obj5 = this.c;
            fdcgVar = this.b;
            objDividedBy = this.a;
            fctl.b(obj);
            obj3 = obj5;
        }
        if (!(this.e.f instanceof dnzn)) {
            return fctx.a;
        }
        dmmx dmmxVar = this.f;
        this.a = objDividedBy;
        this.b = fdcgVar;
        this.c = obj3;
        this.d = 1;
        dmng dmngVar = dmmxVar.a;
        obj = fdin.a(dmngVar.d.hE(), new dmmw(dmngVar, null), this);
        r1 = obj3;
        if (obj != fcylVar) {
            bitmap = (Bitmap) obj;
            obj2 = r1;
            if (bitmap == null) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnzq(this.e, this.f, fcxyVar);
    }
}
