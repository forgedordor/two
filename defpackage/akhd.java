package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akhd extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ BugleConversation d;
    final /* synthetic */ akhf e;
    final /* synthetic */ aoer f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akhd(BugleConversation bugleConversation, akhf akhfVar, aoer aoerVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = bugleConversation;
        this.e = akhfVar;
        this.f = aoerVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akhd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0116, code lost:
    
        if (r11 != r0) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ajts ajtsVar;
        Iterable iterable;
        Iterator it;
        Object objC;
        axcm axcmVar;
        awnf awnfVar;
        axcm axcmVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = ((DefaultConversation) this.d).f.b();
            eijuVarB.getClass();
            this.c = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                ajtsVar = (ajts) this.a;
                fctl.b(obj);
                obj.getClass();
                aoer aoerVar = this.f;
                iterable = (Iterable) obj;
                if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        if (fdbq.f(((aoer) it.next()).h(), aoerVar.h())) {
                            if (!ajtsVar.s()) {
                                return akgz.a;
                            }
                            akhf akhfVar = this.e;
                            this.a = null;
                            this.c = 3;
                            obj = eicj.a(akhfVar.b, new akhe(akhfVar, aoerVar, null), this);
                            if (obj != fcylVar) {
                                akhf akhfVar2 = this.e;
                                axcm axcmVar3 = (axcm) obj;
                                eiju eijuVarB2 = ((DefaultConversation) this.d).f.b();
                                eijuVarB2.getClass();
                                this.a = axcmVar3;
                                awnf awnfVar2 = akhfVar2.e;
                                this.b = awnfVar2;
                                this.c = 4;
                                objC = fdxs.c(eijuVarB2, this);
                                if (objC != fcylVar) {
                                }
                            }
                            return fcylVar;
                        }
                    }
                }
                return akgy.a;
            }
            if (i == 3) {
                fctl.b(obj);
                akhf akhfVar22 = this.e;
                axcm axcmVar32 = (axcm) obj;
                eiju eijuVarB22 = ((DefaultConversation) this.d).f.b();
                eijuVarB22.getClass();
                this.a = axcmVar32;
                awnf awnfVar22 = akhfVar22.e;
                this.b = awnfVar22;
                this.c = 4;
                objC = fdxs.c(eijuVarB22, this);
                if (objC != fcylVar) {
                    axcmVar = axcmVar32;
                    obj = objC;
                    awnfVar = awnfVar22;
                    awjl awjlVarG = ((ajts) obj).G();
                    this.a = axcmVar;
                    this.b = null;
                    this.c = 5;
                    obj = awnfVar.k(awjlVarG, this);
                    if (obj != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 4) {
                Object obj2 = this.b;
                axcmVar = (axcm) this.a;
                fctl.b(obj);
                awnfVar = obj2;
                awjl awjlVarG2 = ((ajts) obj).G();
                this.a = axcmVar;
                this.b = null;
                this.c = 5;
                obj = awnfVar.k(awjlVarG2, this);
                if (obj != fcylVar) {
                    axcmVar2 = axcmVar;
                    akhf akhfVar3 = this.e;
                    this.a = akhfVar3;
                    this.c = 6;
                    obj = akhfVar3.d.a(axcmVar2, (awpx) obj, this);
                }
                return fcylVar;
            }
            if (i != 5) {
                fctl.b(obj);
                chce chceVar = (chce) obj;
                if (chceVar instanceof chcd) {
                    return akhb.a;
                }
                if (chceVar instanceof chcc) {
                    return akha.a;
                }
                throw new fctg();
            }
            axcmVar2 = (axcm) this.a;
            fctl.b(obj);
            akhf akhfVar32 = this.e;
            this.a = akhfVar32;
            this.c = 6;
            obj = akhfVar32.d.a(axcmVar2, (awpx) obj, this);
        }
        ajtsVar = (ajts) obj;
        if (!ajtsVar.S() || ajtsVar.c() != ajlj.GROUP) {
            throw new IllegalArgumentException("Conversation is not a RCS group");
        }
        eiju eijuVarB3 = ((DefaultConversation) this.d).g.b();
        eijuVarB3.getClass();
        this.a = ajtsVar;
        this.c = 2;
        obj = fdxs.c(eijuVarB3, this);
        if (obj != fcylVar) {
            obj.getClass();
            aoer aoerVar2 = this.f;
            iterable = (Iterable) obj;
            if (iterable instanceof Collection) {
            }
            it = iterable.iterator();
            while (it.hasNext()) {
            }
            return akgy.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akhd(this.d, this.e, this.f, fcxyVar);
    }
}
