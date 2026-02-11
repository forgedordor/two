package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agru extends fcyz implements fdat {
    int a;
    final /* synthetic */ agrv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agru(agrv agrvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = agrvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agru) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        if (r9 == r0) goto L30;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        fctl.b(obj);
        if (i2 == 0) {
            agqq agqqVar = (agqq) ((Optional) this.b.b.b()).get();
            this.a = 1;
            obj = agqm.a(agqqVar, null, true, this, 1);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            i = ((Boolean) obj).booleanValue() ? 4 : 3;
        }
        ailn ailnVarA = ((aimb) this.b.a.b()).a();
        ailnVarA.d(emxt.BARD_EVENT);
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.BARD_EVENT;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        emny emnyVarA = emnx.a((emnv) emnw.a.createBuilder());
        emnv emnvVar = emnyVarA.a;
        emnvVar.copyOnWrite();
        emnw emnwVar = (emnw) emnvVar.instance;
        emnwVar.c = Integer.valueOf(i - 1);
        emnwVar.b = 1;
        emnw emnwVarA = emnyVarA.a();
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        ellhVar2.bX = emnwVarA;
        ellhVar2.h |= 64;
        ailnVarA.j(ellgVar, aioj.LOG_SPEC_BARD_EVENTS);
        return fctx.a;
        List list = ((agqo) obj).b;
        i = 2;
        if (!list.contains(agqp.a)) {
            if (list.contains(agqp.c)) {
                return fctx.a;
            }
            agrv agrvVar = this.b;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (agrvVar.e.contains((agqp) list.get(i3))) {
                    i = 1;
                    break;
                }
            }
            cgte cgteVar = (cgte) agrvVar.c.b();
            Object objB = agrvVar.d.b();
            objB.getClass();
            this.a = 2;
            obj = cgteVar.h((efwo) objB, this);
        }
        ailn ailnVarA2 = ((aimb) this.b.a.b()).a();
        ailnVarA2.d(emxt.BARD_EVENT);
        ellg ellgVar2 = (ellg) ellh.a.createBuilder();
        ellf ellfVar2 = ellf.BARD_EVENT;
        ellgVar2.copyOnWrite();
        ellh ellhVar3 = (ellh) ellgVar2.instance;
        ellhVar3.j = ellfVar2.f11do;
        ellhVar3.b |= 1;
        emny emnyVarA2 = emnx.a((emnv) emnw.a.createBuilder());
        emnv emnvVar2 = emnyVarA2.a;
        emnvVar2.copyOnWrite();
        emnw emnwVar2 = (emnw) emnvVar2.instance;
        emnwVar2.c = Integer.valueOf(i - 1);
        emnwVar2.b = 1;
        emnw emnwVarA2 = emnyVarA2.a();
        ellgVar2.copyOnWrite();
        ellh ellhVar22 = (ellh) ellgVar2.instance;
        ellhVar22.bX = emnwVarA2;
        ellhVar22.h |= 64;
        ailnVarA2.j(ellgVar2, aioj.LOG_SPEC_BARD_EVENTS);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new agru(this.b, fcxyVar);
    }
}
