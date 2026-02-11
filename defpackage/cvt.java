package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cvt extends fcyy implements fdat {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    int f;
    long g;
    int h;
    final /* synthetic */ cvu i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvt(cvu cvuVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.i = cvuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cvt) c((fdex) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004b -> B:11:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0065 -> B:18:0x0089). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0085 -> B:18:0x0089). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0049 -> B:21:0x0092). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdex fdexVar;
        Object obj2;
        long[] jArr;
        int length;
        int i;
        long j;
        fcyl fcylVar = fcyl.a;
        if (this.h == 0) {
            fctl.b(obj);
            fdexVar = (fdex) this.j;
            cvr cvrVar = this.i.b;
            obj2 = cvrVar.b;
            jArr = cvrVar.a;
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
        int i2 = this.f;
        int i3 = this.e;
        long j2 = this.g;
        i = this.d;
        int i4 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.a;
        fdex fdexVar2 = (fdex) this.j;
        fctl.b(obj);
        long[] jArr2 = obj3;
        Object obj5 = obj4;
        j2 >>= 8;
        i2++;
        long[] jArr3 = jArr2;
        Object obj6 = obj5;
        if (i2 < i3) {
            if (i3 == 8) {
                length = i4;
                jArr = jArr3;
                obj2 = obj6;
                fdexVar = fdexVar2;
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        fdexVar2 = fdexVar;
                        i2 = 0;
                        jArr3 = jArr;
                        obj6 = obj2;
                        i3 = 8 - ((~(i - length)) >>> 31);
                        i4 = length;
                        j2 = j;
                        if (i2 < i3) {
                            jArr2 = jArr3;
                            obj5 = obj6;
                            if ((255 & j2) < 128) {
                                Object obj7 = ((Object[]) obj6)[(i << 3) + i2];
                                this.j = fdexVar2;
                                this.a = obj6;
                                this.b = jArr3;
                                this.c = i4;
                                this.d = i;
                                this.g = j2;
                                this.e = i3;
                                this.f = i2;
                                this.h = 1;
                                jArr2 = jArr3;
                                obj5 = obj6;
                                if (fdexVar2.a(obj7, this) == fcylVar) {
                                    return fcylVar;
                                }
                            }
                            j2 >>= 8;
                            i2++;
                            long[] jArr32 = jArr2;
                            Object obj62 = obj5;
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
        cvt cvtVar = new cvt(this.i, fcxyVar);
        cvtVar.j = obj;
        return cvtVar;
    }
}
