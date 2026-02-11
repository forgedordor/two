package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cfui extends fcyz implements fdat {
    int a;
    final /* synthetic */ ezkl b;
    final /* synthetic */ cfut c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfui(ezkl ezklVar, cfut cfutVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ezklVar;
        this.c = cfutVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cfui) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002f -> B:13:0x0031). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctk fctkVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i != 0 && i == 1) {
            fctl.b(obj);
            ekrg ekrgVar = cfut.a;
            ezkn ezknVar = (ezkn) ezlb.a.createBuilder();
            ezknVar.getClass();
            ezkv ezkvVar = (ezkv) ezkw.a.createBuilder();
            ezkvVar.getClass();
            evsn evsnVarBuild = ezkvVar.build();
            evsnVarBuild.getClass();
            ezknVar.copyOnWrite();
            ezlb ezlbVar = (ezlb) ezknVar.instance;
            ezlbVar.c = (ezkw) evsnVarBuild;
            ezlbVar.b = 3;
            evsn evsnVarBuild2 = ezknVar.build();
            evsnVarBuild2.getClass();
            fctkVar = new fctk((ezlb) evsnVarBuild2);
            this.a = 2;
            if (this.c.j.fO(fctkVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        long j = fdhi.a;
        ezjz ezjzVar = this.b.d;
        if (ezjzVar == null) {
            ezjzVar = ezjz.a;
        }
        long jG = fdhk.g(Math.max(10L, ezjzVar.b), fdhl.d);
        this.a = 1;
        if (fdkj.d(jG, this) != fcylVar) {
            ekrg ekrgVar2 = cfut.a;
            ezkn ezknVar2 = (ezkn) ezlb.a.createBuilder();
            ezknVar2.getClass();
            ezkv ezkvVar2 = (ezkv) ezkw.a.createBuilder();
            ezkvVar2.getClass();
            evsn evsnVarBuild3 = ezkvVar2.build();
            evsnVarBuild3.getClass();
            ezknVar2.copyOnWrite();
            ezlb ezlbVar2 = (ezlb) ezknVar2.instance;
            ezlbVar2.c = (ezkw) evsnVarBuild3;
            ezlbVar2.b = 3;
            evsn evsnVarBuild22 = ezknVar2.build();
            evsnVarBuild22.getClass();
            fctkVar = new fctk((ezlb) evsnVarBuild22);
            this.a = 2;
            if (this.c.j.fO(fctkVar, this) != fcylVar) {
                long j2 = fdhi.a;
                ezjz ezjzVar2 = this.b.d;
                if (ezjzVar2 == null) {
                }
                long jG2 = fdhk.g(Math.max(10L, ezjzVar2.b), fdhl.d);
                this.a = 1;
                if (fdkj.d(jG2, this) != fcylVar) {
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cfui(this.b, this.c, fcxyVar);
    }
}
