package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pgl extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    int f;
    int g;
    final /* synthetic */ ped[] h;
    final /* synthetic */ pgn i;
    final /* synthetic */ pft j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgl(ped[] pedVarArr, pgn pgnVar, pft pftVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = pedVarArr;
        this.i = pgnVar;
        this.j = pftVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((pgl) c((phc) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
    
        if (((defpackage.pgn) r6).d(r11, r5, r10) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        if (((defpackage.pgn) r6).c(r11, r5, r10) != r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0087 -> B:25:0x0088). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        Object obj2;
        Object obj3;
        pft pftVar;
        int i2;
        int i3;
        int i4;
        pft pftVar2;
        fcyl fcylVar = fcyl.a;
        int i5 = this.g;
        if (i5 != 0) {
            if (i5 != 1) {
                i2 = this.f;
                i3 = this.e;
                i4 = this.d;
                Object obj4 = this.c;
                obj3 = this.b;
                obj2 = this.a;
                pftVar2 = obj4;
            } else {
                i2 = this.f;
                i3 = this.e;
                i4 = this.d;
                Object obj5 = this.c;
                obj3 = this.b;
                obj2 = this.a;
                pftVar2 = obj5;
            }
            fctl.b(obj);
            pftVar = pftVar2;
            i = i4;
            i3++;
            if (i3 >= i2) {
                int i6 = i + 1;
                int iOrdinal = ((ped[]) obj2)[i3].ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        this.a = obj2;
                        this.b = obj3;
                        this.c = pftVar;
                        this.d = i6;
                        this.e = i3;
                        this.f = i2;
                        this.g = 1;
                        int i7 = pgn.f;
                    } else {
                        if (iOrdinal != 2) {
                            throw new fctg();
                        }
                        this.a = obj2;
                        this.b = obj3;
                        this.c = pftVar;
                        this.d = i6;
                        this.e = i3;
                        this.f = i2;
                        this.g = 2;
                        int i8 = pgn.f;
                    }
                    i3++;
                    if (i3 >= i2) {
                        return fctx.a;
                    }
                }
                i = i6;
                i3++;
                if (i3 >= i2) {
                }
            }
        } else {
            fctl.b(obj);
            ped[] pedVarArr = this.h;
            pgn pgnVar = this.i;
            pft pftVar3 = this.j;
            int length = pedVarArr.length;
            i = 0;
            obj2 = pedVarArr;
            obj3 = pgnVar;
            pftVar = pftVar3;
            i2 = length;
            i3 = 0;
            if (i3 >= i2) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new pgl(this.h, this.i, this.j, fcxyVar);
    }
}
