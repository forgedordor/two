package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cvb extends fcyy implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    int f;
    int g;
    long h;
    int i;
    final /* synthetic */ cvd j;
    final /* synthetic */ cvc k;
    private /* synthetic */ Object l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvb(cvd cvdVar, cvc cvcVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.j = cvdVar;
        this.k = cvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cvb) c((fdex) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004d -> B:11:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x006a -> B:18:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0095 -> B:18:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x004b -> B:21:0x00a5). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdex fdexVar;
        cvd cvdVar;
        Object obj2;
        long[] jArr;
        int length;
        int i;
        long j;
        fcyl fcylVar = fcyl.a;
        if (this.i == 0) {
            fctl.b(obj);
            fdexVar = (fdex) this.l;
            cvdVar = this.j;
            obj2 = this.k;
            jArr = cvdVar.a.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i = 0;
                j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i != length) {
                }
            }
            return fctx.a;
        }
        int i2 = this.g;
        int i3 = this.f;
        long j2 = this.h;
        int i4 = this.e;
        int i5 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object obj5 = this.a;
        fdex fdexVar2 = (fdex) this.l;
        fctl.b(obj);
        long[] jArr2 = obj3;
        cvd cvdVar2 = obj4;
        Object obj6 = obj5;
        j2 >>= 8;
        i2++;
        long[] jArr3 = jArr2;
        cvd cvdVar3 = cvdVar2;
        Object obj7 = obj6;
        if (i2 < i3) {
            if (i3 == 8) {
                int i6 = i5;
                i = i4;
                length = i6;
                jArr = jArr3;
                cvdVar = cvdVar3;
                obj2 = obj7;
                fdexVar = fdexVar2;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8 - ((~(i - length)) >>> 31);
                        int i8 = i;
                        i5 = length;
                        i4 = i8;
                        fdexVar2 = fdexVar;
                        i2 = 0;
                        cvdVar3 = cvdVar;
                        obj7 = obj2;
                        i3 = i7;
                        jArr3 = jArr;
                        j2 = j;
                        if (i2 < i3) {
                            jArr2 = jArr3;
                            cvdVar2 = cvdVar3;
                            obj6 = obj7;
                            if ((255 & j2) < 128) {
                                int i9 = (i4 << 3) + i2;
                                ((cvc) obj7).a = i9;
                                Object obj8 = cvdVar3.a.b[i9];
                                this.l = fdexVar2;
                                this.a = obj7;
                                this.b = cvdVar3;
                                this.c = jArr3;
                                this.d = i5;
                                this.e = i4;
                                this.h = j2;
                                this.f = i3;
                                this.g = i2;
                                this.i = 1;
                                jArr2 = jArr3;
                                cvdVar2 = cvdVar3;
                                obj6 = obj7;
                                if (fdexVar2.a(obj8, this) == fcylVar) {
                                    return fcylVar;
                                }
                            }
                            j2 >>= 8;
                            i2++;
                            long[] jArr32 = jArr2;
                            cvd cvdVar32 = cvdVar2;
                            Object obj72 = obj6;
                            if (i2 < i3) {
                            }
                        }
                    }
                    if (i != length) {
                    }
                }
            }
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cvb cvbVar = new cvb(this.j, this.k, fcxyVar);
        cvbVar.l = obj;
        return cvbVar;
    }
}
