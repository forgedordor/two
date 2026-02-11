package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdqj extends fcyz implements fdau {
    Object a;
    Object b;
    int c;
    /* synthetic */ Object d;
    final /* synthetic */ fdap e;
    final /* synthetic */ fdpl f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdqj(fdap fdapVar, fdpl fdplVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.e = fdapVar;
        this.f = fdplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        fdqj fdqjVar = new fdqj(this.e, this.f, (fcxy) obj3);
        fdqjVar.g = (fdjx) obj;
        fdqjVar.d = (fdpm) obj2;
        return fdqjVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:12:0x0059, B:27:0x00a1], limit reached: 35 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00da -> B:8:0x0047). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fdou fdouVarA;
        Object fdciVar;
        fdch fdchVar;
        feaq feaqVar;
        fdci fdciVar2;
        fdpm fdpmVar2;
        fdou fdouVar;
        Object obj2;
        fdch fdchVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.g;
            fdpmVar = (fdpm) this.d;
            fdouVarA = fdor.a(fdjxVar, fcyi.a, 0, new fdqi(this.f, null));
            fdciVar = new fdci();
        } else {
            if (i == 1) {
                Object obj3 = this.b;
                obj2 = this.a;
                fdouVar = (fdou) this.d;
                fdpmVar2 = (fdpm) this.g;
                fctl.b(obj);
                fdchVar2 = obj3;
                ((fdci) obj2).a = null;
                fdpm fdpmVar3 = fdpmVar2;
                fdchVar = fdchVar2;
                fdciVar = obj2;
                fdouVarA = fdouVar;
                fdpmVar = fdpmVar3;
                boolean z = fdkb.a;
                feaqVar = new feaq(u());
                fdciVar2 = (fdci) fdciVar;
                if (fdciVar2.a != null) {
                    feak.a(feaqVar, fdchVar.a, new fdqe(fdpmVar, fdciVar2, null));
                }
                feaqVar.a(fdouVarA.B(), new fdqf(fdciVar2, fdpmVar, null));
                this.g = fdpmVar;
                this.d = fdouVarA;
                this.a = fdciVar;
                this.b = null;
                this.c = 2;
                if (feaq.d(feaqVar, this) != fcylVar) {
                }
                return fcylVar;
            }
            fdciVar = this.a;
            fdouVarA = (fdou) this.d;
            fdpmVar = (fdpm) this.g;
            fctl.b(obj);
        }
        fdci fdciVar3 = (fdci) fdciVar;
        if (fdciVar3.a == fdwz.c) {
            fdchVar = new fdch();
            Object obj4 = fdciVar3.a;
            if (obj4 != null) {
                fdap fdapVar = this.e;
                fdzi fdziVar = fdwz.a;
                if (obj4 == fdziVar) {
                    obj4 = null;
                }
                long jLongValue = ((Number) fdapVar.invoke(obj4)).longValue();
                fdchVar.a = jLongValue;
                if (jLongValue < 0) {
                    throw new IllegalArgumentException("Debounce timeout should not be negative");
                }
                if (jLongValue == 0) {
                    Object obj5 = fdciVar3.a;
                    if (obj5 == fdziVar) {
                        obj5 = null;
                    }
                    this.g = fdpmVar;
                    this.d = fdouVarA;
                    this.a = fdciVar;
                    this.b = fdchVar;
                    this.c = 1;
                    if (fdpmVar.fO(obj5, this) != fcylVar) {
                        fdou fdouVar2 = fdouVarA;
                        obj2 = fdciVar;
                        fdchVar2 = fdchVar;
                        fdpmVar2 = fdpmVar;
                        fdouVar = fdouVar2;
                        ((fdci) obj2).a = null;
                        fdpm fdpmVar32 = fdpmVar2;
                        fdchVar = fdchVar2;
                        fdciVar = obj2;
                        fdouVarA = fdouVar;
                        fdpmVar = fdpmVar32;
                    }
                }
                return fcylVar;
            }
            boolean z2 = fdkb.a;
            feaqVar = new feaq(u());
            fdciVar2 = (fdci) fdciVar;
            if (fdciVar2.a != null) {
            }
            feaqVar.a(fdouVarA.B(), new fdqf(fdciVar2, fdpmVar, null));
            this.g = fdpmVar;
            this.d = fdouVarA;
            this.a = fdciVar;
            this.b = null;
            this.c = 2;
            if (feaq.d(feaqVar, this) != fcylVar) {
                fdci fdciVar32 = (fdci) fdciVar;
                if (fdciVar32.a == fdwz.c) {
                    return fctx.a;
                }
            }
            return fcylVar;
        }
    }
}
