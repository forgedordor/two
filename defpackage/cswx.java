package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.telecom.PhoneAccount;
import android.widget.Toast;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.gms.duokit.DuoId;
import com.google.android.gms.duokit.SetupDuoRequest;
import com.google.android.gms.duokit.StartCallRequest;
import com.google.android.gms.duokit.StartGroupCreationFlowRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cswx implements csyj {
    public final dcsx b;
    private final Context d;
    private final fcsu e;
    private final csyl f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final aisp k;
    private final fcyh l;
    private final fcyh m;
    private final csze n;
    private final fcsu o;
    private static final crnc c = new crnc(52);
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/video/BugleVideoCalling2");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cswx(Context context, fcsu fcsuVar, csyl csylVar, fcsu fcsuVar2, dcsx dcsxVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, aisp aispVar, fcyh fcyhVar, fcyh fcyhVar2, csze cszeVar, fcsu fcsuVar6) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        dcsxVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        aispVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fcsuVar6.getClass();
        this.d = context;
        this.e = fcsuVar;
        this.f = csylVar;
        this.g = fcsuVar2;
        this.b = dcsxVar;
        this.h = fcsuVar3;
        this.i = fcsuVar4;
        this.j = fcsuVar5;
        this.k = aispVar;
        this.l = fcyhVar;
        this.m = fcyhVar2;
        this.n = cszeVar;
        this.o = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final DuoId i(ResolvedRecipient resolvedRecipient) {
        DuoId duoId = new DuoId();
        duoId.b = resolvedRecipient.g().o();
        return duoId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(int i, ConversationId conversationId, boolean z) {
        ((ains) this.i.b()).e("Bugle.UI.VideoCallButton.Clicked", i);
        elvc elvcVar = (elvc) elve.a.createBuilder();
        elvcVar.getClass();
        elvcVar.copyOnWrite();
        elve elveVar = (elve) elvcVar.instance;
        int i2 = 2;
        elveVar.b |= 2;
        elveVar.d = true;
        if (!z) {
            i2 = 5;
        } else if (((Boolean) csym.f.e()).booleanValue()) {
            i2 = 3;
        } else if (!((Boolean) csym.e.e()).booleanValue()) {
            i2 = ((Boolean) csym.d.e()).booleanValue() ? 4 : 1;
        }
        elvcVar.copyOnWrite();
        elve elveVar2 = (elve) elvcVar.instance;
        elveVar2.e = i2 - 1;
        elveVar2.b |= 128;
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellf ellfVar = ellf.BUGLE_VIDEO_CALL_EVENT;
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.j = ellfVar.f11do;
        ellhVar.b |= 1;
        int iA = csyi.a(i);
        elvcVar.copyOnWrite();
        elve elveVar3 = (elve) elvcVar.instance;
        elveVar3.c = iA - 1;
        elveVar3.b |= 1;
        elve elveVar4 = (elve) elvcVar.build();
        ellgVar.copyOnWrite();
        ellh ellhVar2 = (ellh) ellgVar.instance;
        elveVar4.getClass();
        ellhVar2.Z = elveVar4;
        ellhVar2.c |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
        elkh elkhVar = (elkh) elki.a.createBuilder();
        long jC = ((aika) this.o.b()).c(conversationId.b());
        elkhVar.copyOnWrite();
        elki elkiVar = (elki) elkhVar.instance;
        elkiVar.b |= 65536;
        elkiVar.r = jC;
        ellgVar.copyOnWrite();
        ellh ellhVar3 = (ellh) ellgVar.instance;
        elki elkiVar2 = (elki) elkhVar.build();
        elkiVar2.getClass();
        ellhVar3.m = elkiVar2;
        ellhVar3.b |= 8;
        ((aill) this.j.b()).j(ellgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csyj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ekgb ekgbVar, ConversationId conversationId, fcxy fcxyVar) throws Throwable {
        cswr cswrVar;
        aisq aisqVar;
        if (fcxyVar instanceof cswr) {
            cswrVar = (cswr) fcxyVar;
            int i = cswrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cswrVar.c = i - Integer.MIN_VALUE;
            } else {
                cswrVar = new cswr(this, fcxyVar);
            }
        }
        Object obj = cswrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cswrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ((acgu) this.h.b()).a(32);
            aisq aisqVarB = this.k.b(176581, null);
            j(((aobo) ((ResolvedRecipient) fcva.N(ekgbVar)).m()).d, conversationId, false);
            fcyh fcyhVarA = eicg.a(this.m);
            cswq cswqVar = new cswq(null, this, ekgbVar);
            cswrVar.d = aisqVarB;
            cswrVar.c = 1;
            Object objA = fdin.a(fcyhVarA, cswqVar, cswrVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = objA;
            aisqVar = aisqVarB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aisqVar = cswrVar.d;
            fctl.b(obj);
        }
        obj.getClass();
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            aisqVar.b();
            return bool;
        }
        aisz.a(aisqVar, null, 3);
        Toast.makeText(this.d, "Error making video call.", 0).show();
        return bool;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csyj
    public final Object b(ekgb ekgbVar, ajlk ajlkVar, fcxy fcxyVar) {
        if (!ekgbVar.isEmpty() && !ajlkVar.i().g()) {
            csyl csylVar = this.f;
            if (!csylVar.b.isPresent() && Settings.Global.getInt(csylVar.a.getContentResolver(), "vt_ims_enabled", 1) == 1) {
                return fdin.a(eicg.a(this.l), new cswp(null, ekgbVar), fcxyVar);
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csyj
    public final Object c(ResolvedRecipient resolvedRecipient, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.l), new csws(null, this, resolvedRecipient), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csyj
    public final Object d(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.l), new cswt(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v38, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(List list, fcxy fcxyVar) {
        cswu cswuVar;
        List list2;
        eiju eijuVarH;
        eiju eijuVarH2;
        if (fcxyVar instanceof cswu) {
            cswuVar = (cswu) fcxyVar;
            int i = cswuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cswuVar.d = i - Integer.MIN_VALUE;
            } else {
                cswuVar = new cswu(this, fcxyVar);
            }
        }
        Object objD = cswuVar.b;
        Object obj = fcyl.a;
        int i2 = cswuVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            cswuVar.a = list;
            cswuVar.d = 1;
            objD = d(cswuVar);
            list2 = list;
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = cswuVar.a;
            fctl.b(objD);
            list2 = obj2;
        }
        if (((Boolean) objD).booleanValue()) {
            this.n.b(6);
            csxp csxpVar = (csxp) this.g.b();
            ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolvedRecipient) it.next()).g());
            }
            SetupDuoRequest setupDuoRequest = new SetupDuoRequest();
            DuoId[] duoIdArrC = csxp.c(arrayList);
            if (duoIdArrC != null) {
                setupDuoRequest.a = duoIdArrC;
            }
            return eiju.g(drgi.a(csxpVar.b.c(setupDuoRequest))).h(new ejvr() { // from class: csxl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj3) {
                    return true;
                }
            }, eoqg.a);
        }
        if (list2.size() != 1) {
            this.n.a();
            csxp csxpVar2 = (csxp) this.g.b();
            ArrayList arrayList2 = new ArrayList(fcva.p(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ResolvedRecipient) it2.next()).g());
            }
            DuoId[] duoIdArrC2 = csxp.c(arrayList2);
            if (duoIdArrC2 == null) {
                eijuVarH = eijx.e(false);
            } else {
                StartGroupCreationFlowRequest startGroupCreationFlowRequest = new StartGroupCreationFlowRequest();
                startGroupCreationFlowRequest.a = duoIdArrC2;
                startGroupCreationFlowRequest.c = true;
                startGroupCreationFlowRequest.b = csyh.a.d;
                eijuVarH = eiju.g(drgi.a(csxpVar2.b.e(startGroupCreationFlowRequest))).h(new ejvr() { // from class: csxm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj3) {
                        return true;
                    }
                }, eoqg.a);
            }
            eijuVarH.getClass();
            return eijuVarH;
        }
        this.n.a();
        csxp csxpVar3 = (csxp) this.g.b();
        alqm alqmVarG = ((ResolvedRecipient) fcva.X(list2)).g();
        cczv cczvVar = alvx.a;
        String strP = alqmVarG.p(((Boolean) new alul().get()).booleanValue());
        if (strP == null) {
            ekrw ekrwVarJ = csxp.a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/video/DuoKitVideoCalling", "launchCall", 85, "DuoKitVideoCalling.java")).q("Fail to get destination from messageIdentity.");
            eijuVarH2 = eijx.e(false);
        } else {
            DuoId duoId = new DuoId();
            duoId.b = strP;
            dcss.a(duoId);
            StartCallRequest startCallRequest = new StartCallRequest();
            startCallRequest.a = duoId;
            startCallRequest.c = true;
            startCallRequest.d = csyh.a.d;
            eijuVarH2 = eiju.g(drgi.a(csxpVar3.b.d(startCallRequest))).h(new ejvr() { // from class: csxk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj3) {
                    return true;
                }
            }, eoqg.a);
        }
        eijuVarH2.getClass();
        return eijuVarH2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v37, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csyj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ekgb ekgbVar, ekgb ekgbVar2, ajlk ajlkVar, fcxy fcxyVar) throws Throwable {
        cswv cswvVar;
        int i;
        ekgb ekgbVar3;
        int i2;
        ekgb ekgbVar4;
        boolean z;
        PhoneAccount phoneAccountA;
        boolean zHasCapabilities;
        ekgb ekgbVar5;
        if (fcxyVar instanceof cswv) {
            cswvVar = (cswv) fcxyVar;
            int i3 = cswvVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cswvVar.e = i3 - Integer.MIN_VALUE;
            } else {
                cswvVar = new cswv(this, fcxyVar);
            }
        }
        Object objC = cswvVar.c;
        fcyl fcylVar = fcyl.a;
        int i4 = cswvVar.e;
        boolean z2 = false;
        if (i4 == 0) {
            fctl.b(objC);
            i = (ajlkVar.c() == ajlj.ONE_ON_ONE && ekgbVar.size() == 1) ? 1 : 0;
            if (ekgbVar2.size() == 1) {
                eiju eijuVarB = ((aoer) fcva.X(ekgbVar2)).f().b();
                eijuVarB.getClass();
                cswvVar.a = ekgbVar;
                cswvVar.b = i;
                cswvVar.e = 1;
                objC = fdxs.c(eijuVarB, cswvVar);
                if (objC != fcylVar) {
                    ekgbVar3 = ekgbVar;
                    i2 = i;
                }
                return fcylVar;
            }
            ekgbVar4 = ekgbVar;
            i2 = i;
            z = false;
            boolean z3 = !((Boolean) csym.e.e()).booleanValue() || ((Boolean) csym.d.e()).booleanValue() || ((Boolean) csym.f.e()).booleanValue();
            if (i2 != 0 && z && z3 && craf.e && (phoneAccountA = ((csyf) ((cszd) this.e.b()).c.b()).a()) != null) {
                zHasCapabilities = phoneAccountA.hasCapabilities(1024);
                boolean zHasCapabilities2 = phoneAccountA.hasCapabilities(8);
                cqbd cqbdVarA = cszd.a.a();
                cqbdVarA.I("Phone account has CAPABILITY_SUPPORTS_VIDEO_CALLING: ");
                cqbdVarA.J(zHasCapabilities);
                cqbdVarA.I(" has CAPABILITY_VIDEO_CALLING: ");
                cqbdVarA.J(zHasCapabilities2);
                cqbdVarA.r();
                if (zHasCapabilities && zHasCapabilities2) {
                    eiju eijuVarB2 = ((ResolvedRecipient) fcva.X(ekgbVar4)).E(2).b();
                    eijuVarB2.getClass();
                    cswvVar.a = ekgbVar4;
                    cswvVar.e = 2;
                    objC = fdxs.c(eijuVarB2, cswvVar);
                    if (objC != fcylVar) {
                        ekgbVar5 = ekgbVar4;
                        boolean zV = ((anyy) objC).v();
                        z2 = !((Boolean) csym.c.e()).booleanValue() ? true : true;
                        return Boolean.valueOf(z2);
                    }
                    return fcylVar;
                }
            }
            return false;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = cswvVar.a;
            fctl.b(objC);
            ekgbVar5 = obj;
            boolean zV2 = ((anyy) objC).v();
            if ((!((Boolean) csym.c.e()).booleanValue() && zV2) || (fdbq.f((crnc) ((ResolvedRecipient) fcva.X(ekgbVar5)).g().f().get(), c) && ((Boolean) csym.f.e()).booleanValue())) {
            }
            return Boolean.valueOf(z2);
        }
        i2 = cswvVar.b;
        Object obj2 = cswvVar.a;
        fctl.b(objC);
        ekgbVar3 = obj2;
        if (!((aoio) objC).a()) {
            i = i2;
            ekgbVar = ekgbVar3;
            ekgbVar4 = ekgbVar;
            i2 = i;
            z = false;
            if (((Boolean) csym.e.e()).booleanValue()) {
            }
            if (i2 != 0) {
            }
            return false;
        }
        z = true;
        ekgbVar4 = ekgbVar3;
        if (((Boolean) csym.e.e()).booleanValue()) {
        }
        if (i2 != 0) {
            zHasCapabilities = phoneAccountA.hasCapabilities(1024);
            boolean zHasCapabilities22 = phoneAccountA.hasCapabilities(8);
            cqbd cqbdVarA2 = cszd.a.a();
            cqbdVarA2.I("Phone account has CAPABILITY_SUPPORTS_VIDEO_CALLING: ");
            cqbdVarA2.J(zHasCapabilities);
            cqbdVarA2.I(" has CAPABILITY_VIDEO_CALLING: ");
            cqbdVarA2.J(zHasCapabilities22);
            cqbdVarA2.r();
            if (zHasCapabilities) {
                eiju eijuVarB22 = ((ResolvedRecipient) fcva.X(ekgbVar4)).E(2).b();
                eijuVarB22.getClass();
                cswvVar.a = ekgbVar4;
                cswvVar.e = 2;
                objC = fdxs.c(eijuVarB22, cswvVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csyj
    public final Object g(ResolvedRecipient resolvedRecipient, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.l), new csww(null, this, resolvedRecipient), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csyj
    public final void h(ResolvedRecipient resolvedRecipient, ConversationId conversationId) throws IOException {
        aisq aisqVarB = this.k.b(176581, null);
        Uri uriFromParts = Uri.fromParts("tel", resolvedRecipient.g().p(true), null);
        Intent intentA = aiiw.d("android.intent.action.CALL").a();
        intentA.getClass();
        intentA.setData(uriFromParts);
        intentA.putExtra("android.telecom.extra.START_CALL_WITH_VIDEO_STATE", 3);
        intentA.addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
        j(((aobo) resolvedRecipient.m()).d, conversationId, true);
        try {
            aisqVarB.b();
            eiid.o(this.d, intentA);
        } catch (ActivityNotFoundException unused) {
            aisz.a(aisqVarB, null, 3);
            Toast.makeText(this.d, "Error making LTE video call.", 0).show();
        }
    }
}
