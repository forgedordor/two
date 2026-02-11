package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cude implements cucy {
    public final Context a;
    public final ConversationId b;
    public final cudy c;
    public final ctuu d;
    public final fcsu e;
    public final fcsu f;
    public final cuei g;
    private final fdjx h;
    private final ctvb i;
    private final cucl j;
    private final fcsu k;
    private final asgz l;
    private final fcsu m;
    private final aqiu n;
    private final asdu o;
    private final aquo p;
    private final fcsu q;
    private final ardr r;
    private final cuce s;
    private final cuci t;
    private final fdvc u;
    private final fdvc v;
    private final fdvc w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cude(Context context, fdjx fdjxVar, ConversationId conversationId, cudy cudyVar, ctvb ctvbVar, ctuu ctuuVar, cuei cueiVar, cucl cuclVar, final afzc afzcVar, cubt cubtVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, asgz asgzVar, fcsu fcsuVar4, fcsu fcsuVar5, aqiu aqiuVar, asdu asduVar, aquo aquoVar, fcsu fcsuVar6, ardr ardrVar) {
        context.getClass();
        fdjxVar.getClass();
        cudyVar.getClass();
        ctvbVar.getClass();
        ctuuVar.getClass();
        cueiVar.getClass();
        cuclVar.getClass();
        afzcVar.getClass();
        cubtVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        aqiuVar.getClass();
        asduVar.getClass();
        aquoVar.getClass();
        fcsuVar6.getClass();
        ardrVar.getClass();
        this.a = context;
        this.h = fdjxVar;
        this.b = conversationId;
        this.c = cudyVar;
        this.i = ctvbVar;
        this.d = ctuuVar;
        this.g = cueiVar;
        this.j = cuclVar;
        this.k = fcsuVar;
        this.e = fcsuVar3;
        this.l = asgzVar;
        this.m = fcsuVar4;
        this.f = fcsuVar5;
        this.n = aqiuVar;
        this.o = asduVar;
        this.p = aquoVar;
        this.q = fcsuVar6;
        this.r = ardrVar;
        cuce cuceVar = new cuce(new djkj(new djki(asgzVar.a(), aqiuVar.a(), ((asdx) fcsuVar6.b()).a()), 31), new ctye((String) null, (List) null, (fdae) null, (String) null, new ctyd(asduVar.a(), asgzVar.a(), aquoVar.a()), (fdae) null, 95));
        this.s = cuceVar;
        dihq dihqVarB = b(((asdv) fcsuVar3.b()).a() ? afzcVar.i(agbf.a) : !cueiVar.a, new fdae() { // from class: cucz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ctuu ctuuVar2 = this.a.d;
                ctuuVar2.h();
                if (afzcVar.j(agbf.a)) {
                    ctuuVar2.d();
                }
                return fctx.a;
            }
        });
        String string = context.getString(true != ardrVar.a() ? R.string.start_chat_top_app_bar_title_single : R.string.start_chat_top_app_bar_title_single_v2);
        string.getClass();
        cuci cuciVar = new cuci(new dloh(new dlnp(string, null, null, false, null, null, null, 254), dihqVarB, null, false, false, null, null, 116), false);
        this.t = cuciVar;
        this.u = fdtg.b(cubtVar.a(), fdjxVar, fdur.a(0L, 3), cuceVar);
        this.v = fdtg.b(fdud.a(((cuec) fcsuVar.b()).a(), cudyVar.a(), ((ctrq) fcsuVar4.b()).c(), new cudc(this, afzcVar, null)), fdjxVar, fdur.a(0L, 3), cuciVar);
        this.w = fdtg.b(cuclVar.a(), fdjxVar, fdur.a(0L, 3), new cucx());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cucy
    public final cudh a() {
        return new cudh(this.u, this.v, this.w, new cudg(((asdv) this.e.b()).a(), this.l.a(), 8));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dihq b(boolean z, fdae fdaeVar) {
        Context context = this.a;
        djrr djrrVar = djrr.q;
        String string = context.getString(R.string.start_chat_top_app_bar_back);
        string.getClass();
        return new dihq(string, djrrVar, false, false, false, z, null, false, null, fdaeVar, 988);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, fcxy fcxyVar) throws Throwable {
        cuda cudaVar;
        if (fcxyVar instanceof cuda) {
            cudaVar = (cuda) fcxyVar;
            int i = cudaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cudaVar.c = i - Integer.MIN_VALUE;
            } else {
                cudaVar = new cuda(this, fcxyVar);
            }
        }
        Object objB = cudaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cudaVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objB);
            ctvb ctvbVar = this.i;
            cudaVar.c = 1;
            objB = ctvbVar.b(list, cudaVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        Iterable iterable = (Iterable) objB;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((ctva) it.next()).b) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
    
        if (r14 == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        if (r14 != r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        if (r14 == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0102, code lost:
    
        if (r14 == r1) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(aoer aoerVar, cudx cudxVar, fcxy fcxyVar) {
        cudd cuddVar;
        anpj anpjVarF;
        eiju eijuVarB;
        anpj anpjVarF2;
        eiju eijuVarB2;
        if (fcxyVar instanceof cudd) {
            cuddVar = (cudd) fcxyVar;
            int i = cuddVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cuddVar.c = i - Integer.MIN_VALUE;
            } else {
                cuddVar = new cudd(this, fcxyVar);
            }
        }
        Object objC = cuddVar.a;
        Object obj = fcyl.a;
        int i2 = cuddVar.c;
        int i3 = R.string.contact_picker_title_rcs_group;
        boolean zA = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (this.b != null) {
                return new Integer(R.string.contact_picker_title_add_people);
            }
            cueh cuehVar = cudxVar.d;
            if (cuehVar == cueh.b) {
                if (cudxVar.e.isEmpty()) {
                    return new Integer(true != this.r.a() ? R.string.start_chat_top_app_bar_title_group : R.string.start_chat_top_app_bar_title_group_v2);
                }
                if (aoerVar == null || (anpjVarF2 = aoerVar.f()) == null || (eijuVarB2 = anpjVarF2.b()) == null) {
                    if (zA) {
                    }
                    i3 = R.string.contact_picker_title_mms_group;
                    return new Integer(i3);
                }
                cuddVar.d = cudxVar;
                cuddVar.c = 1;
                objC = fdxs.c(eijuVarB2, cuddVar);
            } else {
                if (cuehVar != cueh.c || cudxVar.e.size() <= 1) {
                    return new Integer(true != this.r.a() ? R.string.start_chat_top_app_bar_title_single : R.string.start_chat_top_app_bar_title_single_v2);
                }
                if (aoerVar == null || (anpjVarF = aoerVar.f()) == null || (eijuVarB = anpjVarF.b()) == null) {
                    if (zA) {
                    }
                    i3 = R.string.contact_picker_title_mms_group;
                    return new Integer(i3);
                }
                cuddVar.d = cudxVar;
                cuddVar.c = 3;
                objC = fdxs.c(eijuVarB, cuddVar);
            }
            return obj;
        }
        if (i2 == 1) {
            cudx cudxVar2 = cuddVar.d;
            fctl.b(objC);
            cudxVar = cudxVar2;
            aoio aoioVar = (aoio) objC;
            if (aoioVar != null) {
                zA = aoioVar.a();
            }
            if (zA) {
                List list = cudxVar.e;
                cuddVar.d = null;
                cuddVar.c = 2;
                objC = c(list, cuddVar);
            }
            i3 = R.string.contact_picker_title_mms_group;
            return new Integer(i3);
        }
        if (i2 == 2) {
            fctl.b(objC);
            if (!((Boolean) objC).booleanValue()) {
                i3 = R.string.contact_picker_title_mms_group;
            } else if (this.r.a()) {
                i3 = R.string.contact_picker_title_rcs_group_v2;
            }
            return new Integer(i3);
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            if (!((Boolean) objC).booleanValue()) {
                i3 = R.string.contact_picker_title_mms_group;
            }
            return new Integer(i3);
        }
        cudx cudxVar3 = cuddVar.d;
        fctl.b(objC);
        cudxVar = cudxVar3;
        aoio aoioVar2 = (aoio) objC;
        if (aoioVar2 != null) {
            zA = aoioVar2.a();
        }
        if (zA) {
            List list2 = cudxVar.e;
            cuddVar.d = null;
            cuddVar.c = 4;
            objC = c(list2, cuddVar);
        }
        i3 = R.string.contact_picker_title_mms_group;
        return new Integer(i3);
    }
}
