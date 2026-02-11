package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aklw implements cdfg {
    public final Conversation a;
    private final fdjx b;
    private final fcsu c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aklw(Conversation conversation, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        this.a = conversation;
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        aklr aklrVar;
        cdew cdewVar;
        cdew cdewVar2;
        if (fcxyVar instanceof aklr) {
            aklrVar = (aklr) fcxyVar;
            int i = aklrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aklrVar.c = i - Integer.MIN_VALUE;
            } else {
                aklrVar = new aklr(this, fcxyVar);
            }
        }
        Object obj = aklrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aklrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cdew cdewVar3 = new cdew();
            cdewVar3.b("conversation_type");
            eiju eijuVarB = ((DefaultConversation) this.a).f.b();
            eijuVarB.getClass();
            aklrVar.d = cdewVar3;
            aklrVar.e = cdewVar3;
            aklrVar.c = 1;
            Object objC = fdxs.c(eijuVarB, aklrVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            cdewVar = cdewVar3;
            obj = objC;
            cdewVar2 = cdewVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cdewVar = aklrVar.e;
            cdewVar2 = aklrVar.d;
            fctl.b(obj);
        }
        cdewVar.c(String.valueOf(((ajts) obj).A()));
        return cdewVar2.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju b() {
        return cdfd.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju c() {
        return cdfd.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju d() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new aklv(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r8 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c2, code lost:
    
        if (r8 != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e3, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c2 -> B:34:0x00c4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        akls aklsVar;
        Iterator it;
        boolean z;
        if (fcxyVar instanceof akls) {
            aklsVar = (akls) fcxyVar;
            int i = aklsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aklsVar.d = i - Integer.MIN_VALUE;
            } else {
                aklsVar = new akls(this, fcxyVar);
            }
        }
        Object objC = aklsVar.b;
        Object obj = fcyl.a;
        int i2 = aklsVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((DefaultConversation) this.a).d.b();
            eijuVarB.getClass();
            aklsVar.d = 1;
            objC = fdxs.c(eijuVarB, aklsVar);
        } else if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = aklsVar.a;
            fctl.b(objC);
            Iterator it2 = obj2;
            it = it2;
            if (!((Boolean) objC).booleanValue()) {
                z = false;
                return fdbq.f(Boolean.valueOf(z), true) ? cdgn.a : cdgn.b;
            }
            if (it.hasNext()) {
                aubq aubqVar = (aubq) ((Optional) it.next()).get();
                aklsVar.a = it;
                aklsVar.d = 2;
                objC = g(aubqVar, aklsVar);
                it2 = it;
            }
            z = true;
            if (fdbq.f(Boolean.valueOf(z), true)) {
            }
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it3 = iterable.iterator();
        while (it3.hasNext()) {
            arrayList.add(((ResolvedRecipient) it3.next()).g().e());
        }
        List listG = fdey.g(new fdfs(fcva.ax(arrayList), new fdap() { // from class: aklq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj3) {
                return Boolean.valueOf(((Optional) obj3).isPresent());
            }
        }));
        if (listG.size() < arrayList.size()) {
            return cdgn.c;
        }
        if (!listG.isEmpty()) {
            it = listG.iterator();
            if (it.hasNext()) {
            }
        }
        z = true;
        if (fdbq.f(Boolean.valueOf(z), true)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) {
        aklt akltVar;
        cdew cdewVar;
        if (fcxyVar instanceof aklt) {
            akltVar = (aklt) fcxyVar;
            int i = akltVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akltVar.c = i - Integer.MIN_VALUE;
            } else {
                akltVar = new aklt(this, fcxyVar);
            }
        }
        Object obj = akltVar.a;
        Object obj2 = fcyl.a;
        int i2 = akltVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cdew cdewVar2 = new cdew();
            cdewVar2.b("everyone_gm");
            akltVar.d = cdewVar2;
            akltVar.c = 1;
            Object objE = e(akltVar);
            if (objE == obj2) {
                return obj2;
            }
            cdewVar = cdewVar2;
            obj = objE;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cdewVar = akltVar.d;
            fctl.b(obj);
        }
        cdewVar.c(((cdgn) obj).name());
        return cdewVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(aubq aubqVar, fcxy fcxyVar) throws Throwable {
        aklu akluVar;
        if (fcxyVar instanceof aklu) {
            akluVar = (aklu) fcxyVar;
            int i = akluVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akluVar.c = i - Integer.MIN_VALUE;
            } else {
                akluVar = new aklu(this, fcxyVar);
            }
        }
        Object objC = akluVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akluVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((asxy) this.d.b()).b(aubqVar);
            akluVar.c = 1;
            objC = fdxs.c(eijuVarB, akluVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        awhp awhpVarB = awhq.b(((asts) objC).a());
        int i3 = Integer.parseInt("1");
        String strA = awhpVarB.a("mms-group-upgrade");
        if (strA == null) {
            strA = "0";
        }
        Integer numG = fdgn.g(strA);
        return Boolean.valueOf((numG != null ? numG.intValue() : Integer.MIN_VALUE) >= i3);
    }
}
