package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.util.function.Function$CC;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anmt implements ancm {
    private final anmw a;
    private final crej b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anmt(anmw anmwVar, crej crejVar, fcsu fcsuVar) {
        anmwVar.getClass();
        crejVar.getClass();
        this.a = anmwVar;
        this.b = crejVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Long f(brlo brloVar) {
        ezgi ezgiVarP = brloVar.p();
        ezbn ezbnVar = ezgiVarP.c == 19 ? (ezbn) ezgiVarP.d : ezbn.a;
        ezbnVar.getClass();
        ezpz ezpzVarA = eykd.a(ezbnVar);
        if (ezpzVarA == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.getClass();
        int i = 0;
        calendar.set(13, 0);
        calendar.set(14, 0);
        int i2 = ezpzVarA.b;
        boolean z = (i2 & 2) != 0;
        int i3 = i2 & 1;
        if (z) {
            if (i3 != 0) {
                eyaz eyazVar = ezpzVarA.c;
                if (eyazVar == null) {
                    eyazVar = eyaz.a;
                }
                eyazVar.getClass();
                g(calendar, eyazVar);
                eybm eybmVar = ezpzVarA.d;
                if (eybmVar == null) {
                    eybmVar = eybm.a;
                }
                eybmVar.getClass();
                h(calendar, eybmVar);
            }
            return Long.valueOf(calendar.getTimeInMillis());
        }
        i = i3;
        if (z) {
            eybm eybmVar2 = ezpzVarA.d;
            if (eybmVar2 == null) {
                eybmVar2 = eybm.a;
            }
            eybmVar2.getClass();
            h(calendar, eybmVar2);
        } else if (i != 0) {
            calendar.clear();
            eyaz eyazVar2 = ezpzVarA.c;
            if (eyazVar2 == null) {
                eyazVar2 = eyaz.a;
            }
            eyazVar2.getClass();
            g(calendar, eyazVar2);
        }
        return Long.valueOf(calendar.getTimeInMillis());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void g(Calendar calendar, eyaz eyazVar) {
        calendar.set(eyazVar.b, eyazVar.c, eyazVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void h(Calendar calendar, eybm eybmVar) {
        calendar.set(11, eybmVar.b);
        calendar.set(12, eybmVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancm
    public final brdr a(brdr brdrVar) {
        brna brnaVarA = brnk.a();
        brnaVarA.A("LoadSuggestionShortcutExtension#extendQuery");
        brnaVarA.c(new Function() { // from class: anmn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brmj brmjVar = (brmj) obj;
                fcww fcwwVar = new fcww((byte[]) null);
                fcwwVar.add(brmjVar.a);
                fcwwVar.add(brmjVar.e);
                fcwwVar.add(brmjVar.d);
                fcwwVar.add(brmjVar.g);
                brmk[] brmkVarArr = (brmk[]) fcva.a(fcwwVar).toArray(new brmk[0]);
                return (brmk[]) Arrays.copyOf(brmkVarArr, brmkVarArr.length);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brmz brmzVarB = brnaVarA.b();
        brmk brmkVar = brnk.c.b;
        brao braoVar = MessagesTable.c.a;
        brnj brnjVar = new brnj();
        fcxk fcxkVar = new fcxk();
        crej crejVar = this.b;
        if (crejVar.d()) {
            fcxkVar.add(ezan.CALENDAR);
        }
        if (crejVar.e()) {
            fcxkVar.add(ezan.DUO_CALL);
        }
        if (crejVar.k()) {
            fcxkVar.add(ezan.STARRING);
        }
        brnjVar.f(fcwm.a(fcxkVar));
        brdrVar.H(brmzVarB.t(brmkVar, braoVar, new brnd(brnjVar)).g());
        return brdrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancm
    public final boolean c() {
        Object objE = ((cczi) crbf.bE.get()).e();
        objE.getClass();
        return ((Boolean) objE).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    @Override // defpackage.ancm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(anck anckVar, MessagesTable.BindData bindData, andw andwVar, ekgp ekgpVar, ajts ajtsVar, anbi anbiVar) {
        int iOrdinal;
        boolean z;
        amwc anmrVar;
        bindData.getClass();
        andwVar.getClass();
        ekgpVar.getClass();
        ajtsVar.getClass();
        String[] strArr = brnk.a;
        brlo[] brloVarArr = (brlo[]) bindData.aH("p2p_suggestions", new brlo[0]);
        if (((ascz) this.c.b()).a() && ajtsVar.c() != ajlj.RBM) {
            String[] strArr2 = PartsTable.a;
            dqpd[] dqpdVarArrAH = bindData.aH("parts", new PartsTable.BindData[0]);
            dqpdVarArrAH.getClass();
            ekgb ekgbVarC = ekfv.c(dqpdVarArrAH);
            boolean z2 = true;
            if (ekgbVarC.isEmpty()) {
                z = false;
                if (!ekgbVarC.isEmpty()) {
                    z2 = false;
                    if (!crtr.f() && crtr.e() && z) {
                        anmrVar = new anmq();
                    } else if (z2) {
                        anmrVar = new anmr();
                    }
                    ((anaq) anckVar).e = anmrVar;
                    return;
                }
                ekqh it = ekgbVarC.iterator();
                while (it.hasNext()) {
                    PartsTable.BindData bindData2 = (PartsTable.BindData) it.next();
                    if (le.m(bindData2.I()) || le.z(bindData2.I())) {
                        break;
                    }
                }
                z2 = false;
                if (!crtr.f()) {
                }
                if (z2) {
                }
            } else {
                ekqh it2 = ekgbVarC.iterator();
                while (it2.hasNext()) {
                    PartsTable.BindData bindData3 = (PartsTable.BindData) it2.next();
                    bindData3.getClass();
                    bvdq bvdqVarZ = bindData3.z();
                    if (bvdqVarZ != null && ((iOrdinal = bvdqVarZ.ordinal()) == 2 || iOrdinal == 4 || iOrdinal == 5)) {
                        z = true;
                        break;
                    }
                }
                z = false;
                if (!ekgbVarC.isEmpty()) {
                }
            }
        }
        Iterator itA = fdbd.a(brloVarArr);
        while (itA.hasNext()) {
            brlo brloVar = (brlo) itA.next();
            if (brloVar.n() != ezaj.CONSUMED) {
                brloVar.getClass();
                ezan ezanVarO = brloVar.o();
                amwc anmpVar = null;
                if (ezanVarO != null) {
                    int iOrdinal2 = ezanVarO.ordinal();
                    if (iOrdinal2 == 13) {
                        String strQ = brloVar.q();
                        strQ.getClass();
                        anmpVar = new anmp(3, strQ);
                    } else if (iOrdinal2 == 23) {
                        Long lF = f(brloVar);
                        if (lF != null) {
                            anmpVar = new anmo(lF.longValue(), brloVar);
                        }
                    } else if (iOrdinal2 == 30) {
                        String[] strArr3 = bqsm.a;
                        if (bindData.aH("message_star", new bqrm[0]).length <= 0) {
                            String strQ2 = brloVar.q();
                            strQ2.getClass();
                            anmpVar = new anmp(4, strQ2);
                        }
                    }
                }
                if (anmpVar != null) {
                    anaq anaqVar = (anaq) anckVar;
                    if (anaqVar.e == null) {
                        anaqVar.e = anmpVar;
                    }
                }
            } else if (brloVar.o() == ezan.CALENDAR) {
                ((anaq) anckVar).h = new anms(brloVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ancm
    public final anbf e() {
        return this.a;
    }

    @Override // defpackage.ancm
    public final /* synthetic */ bsje b(bsje bsjeVar) {
        return bsjeVar;
    }
}
