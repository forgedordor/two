package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class csw extends fcyy implements fdat {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    int f;
    long g;
    int h;
    final /* synthetic */ csx i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csw(csx csxVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.i = csxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csw) c((fdex) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0048 -> B:11:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0062 -> B:18:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0091 -> B:19:0x0097). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a5 -> B:24:0x00a6). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdex fdexVar;
        csx csxVar;
        long[] jArr;
        int length;
        int i;
        long j;
        fcyl fcylVar = fcyl.a;
        int i2 = 8;
        if (this.h == 0) {
            fctl.b(obj);
            fdexVar = (fdex) this.j;
            csxVar = this.i;
            jArr = csxVar.a.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i = 0;
                j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                }
            }
            return fctx.a;
        }
        int i3 = this.f;
        int i4 = this.e;
        long j2 = this.g;
        i = this.d;
        int i5 = this.c;
        Object obj2 = this.b;
        Object obj3 = this.a;
        fdex fdexVar2 = (fdex) this.j;
        fctl.b(obj);
        long[] jArr2 = obj2;
        csx csxVar2 = obj3;
        int i6 = i2;
        long[] jArr3 = jArr2;
        csx csxVar3 = csxVar2;
        j2 >>= i6;
        i3++;
        i2 = i6;
        long[] jArr4 = jArr3;
        csx csxVar4 = csxVar3;
        if (i3 < i4) {
            int i7 = i2;
            if (i4 == i7) {
                length = i5;
                jArr = jArr4;
                csxVar = csxVar4;
                fdexVar = fdexVar2;
                if (i != length) {
                    i++;
                    i2 = i7;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        fdexVar2 = fdexVar;
                        i3 = 0;
                        csxVar4 = csxVar;
                        jArr4 = jArr;
                        i4 = 8 - ((~(i - length)) >>> 31);
                        i5 = length;
                        j2 = j;
                        if (i3 < i4) {
                            jArr2 = jArr4;
                            csxVar2 = csxVar4;
                            if ((255 & j2) < 128) {
                                int i8 = (i << 3) + i3;
                                cvo cvoVar = csxVar4.a;
                                i6 = i2;
                                cuc cucVar = new cuc(cvoVar.b[i8], cvoVar.c[i8]);
                                this.j = fdexVar2;
                                this.a = csxVar4;
                                this.b = jArr4;
                                this.c = i5;
                                this.d = i;
                                this.g = j2;
                                this.e = i4;
                                this.f = i3;
                                this.h = 1;
                                jArr3 = jArr4;
                                csxVar3 = csxVar4;
                                if (fdexVar2.a(cucVar, this) == fcylVar) {
                                    return fcylVar;
                                }
                            } else {
                                int i62 = i2;
                                long[] jArr32 = jArr2;
                                csx csxVar32 = csxVar2;
                            }
                            j2 >>= i62;
                            i3++;
                            i2 = i62;
                            long[] jArr42 = jArr32;
                            csx csxVar42 = csxVar32;
                            if (i3 < i4) {
                            }
                        }
                    } else {
                        i7 = i2;
                        if (i != length) {
                        }
                    }
                }
            }
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csw cswVar = new csw(this.i, fcxyVar);
        cswVar.j = obj;
        return cswVar;
    }
}
