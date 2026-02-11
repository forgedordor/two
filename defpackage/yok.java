package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yok extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    int h;
    final /* synthetic */ fduf i;
    final /* synthetic */ yol j;
    final /* synthetic */ Uri k;
    final /* synthetic */ yod l;
    final /* synthetic */ ajlt m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yok(fduf fdufVar, yol yolVar, Uri uri, yod yodVar, ajlt ajltVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.i = fdufVar;
        this.j = yolVar;
        this.k = uri;
        this.l = yodVar;
        this.m = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((yok) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:17:0x006e, B:23:0x00b6], limit reached: 29 */
    /* JADX WARN: Path cross not found for [B:23:0x00b6, B:17:0x006e], limit reached: 29 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0059 -> B:9:0x005c). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        ajlt ajltVar;
        fduf fdufVar;
        Object obj4;
        Object objC;
        Object obj5;
        Object objA;
        fduf fdufVar2;
        ajlt ajltVar2;
        String str;
        diot diotVarE;
        yok yokVar = this;
        fcyl fcylVar = fcyl.a;
        if (yokVar.h != 0) {
            obj5 = yokVar.g;
            objC = yokVar.f;
            Object obj6 = yokVar.e;
            obj2 = yokVar.d;
            obj3 = yokVar.c;
            obj4 = yokVar.b;
            Object obj7 = yokVar.a;
            fctl.b(obj);
            objA = obj;
            ajltVar2 = obj6;
            fdufVar2 = obj7;
            bxfb bxfbVar = (bxfb) objA;
            str = bxfbVar != null ? bxfbVar.a : null;
            Uri uri = bxfbVar != null ? bxfbVar.b : null;
            if (str != null || uri == null) {
                diotVarE = diot.e((diot) obj5, new diku(((yod) obj2).c, null), null, false, 62);
            } else {
                yod yodVar = (yod) obj2;
                boolean z = yodVar.b;
                dkpf dkpfVar = new dkpf(uri, null, null, 0, null, 30);
                String str2 = yodVar.c;
                yol yolVar = (yol) obj4;
                apql apqlVar = yolVar.e;
                diotVarE = diot.e((diot) obj5, new dikw(str, dkpfVar, str2, apqlVar.a() ? yolVar.d.a(ajltVar2) : null, apqlVar.a(), yolVar.f.a(), null), str2, z, 50);
            }
            if (!fdufVar2.g(objC, diotVarE)) {
                yokVar = this;
                ajltVar = ajltVar2;
                fdufVar = fdufVar2;
                objC = fdufVar.c();
                obj5 = (diot) objC;
                fduj fdujVarA = ((yol) obj4).b.a((Uri) obj3);
                yokVar.a = fdufVar;
                yokVar.b = obj4;
                yokVar.c = obj3;
                yokVar.d = obj2;
                yokVar.e = ajltVar;
                yokVar.f = objC;
                yokVar.g = obj5;
                yokVar.h = 1;
                objA = fdtc.a(fdujVarA, yokVar);
                ajltVar2 = ajltVar;
                fdufVar2 = fdufVar;
                if (objA == fcylVar) {
                    return fcylVar;
                }
                bxfb bxfbVar2 = (bxfb) objA;
                if (bxfbVar2 != null) {
                }
                if (bxfbVar2 != null) {
                }
                if (str != null) {
                }
                diotVarE = diot.e((diot) obj5, new diku(((yod) obj2).c, null), null, false, 62);
                if (!fdufVar2.g(objC, diotVarE)) {
                    return fctx.a;
                }
            }
        } else {
            fctl.b(obj);
            fduf fdufVar3 = yokVar.i;
            fdufVar3.getClass();
            yol yolVar2 = yokVar.j;
            Uri uri2 = yokVar.k;
            obj2 = yokVar.l;
            obj3 = uri2;
            ajltVar = yokVar.m;
            fdufVar = fdufVar3;
            obj4 = yolVar2;
            objC = fdufVar.c();
            obj5 = (diot) objC;
            fduj fdujVarA2 = ((yol) obj4).b.a((Uri) obj3);
            yokVar.a = fdufVar;
            yokVar.b = obj4;
            yokVar.c = obj3;
            yokVar.d = obj2;
            yokVar.e = ajltVar;
            yokVar.f = objC;
            yokVar.g = obj5;
            yokVar.h = 1;
            objA = fdtc.a(fdujVarA2, yokVar);
            ajltVar2 = ajltVar;
            fdufVar2 = fdufVar;
            if (objA == fcylVar) {
            }
            bxfb bxfbVar22 = (bxfb) objA;
            if (bxfbVar22 != null) {
            }
            if (bxfbVar22 != null) {
            }
            if (str != null) {
            }
            diotVarE = diot.e((diot) obj5, new diku(((yod) obj2).c, null), null, false, 62);
            if (!fdufVar2.g(objC, diotVarE)) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new yok(this.i, this.j, this.k, this.l, this.m, fcxyVar);
    }
}
