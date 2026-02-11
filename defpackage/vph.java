package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vph extends fcyz implements fday {
    int a;
    int b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    /* synthetic */ Object e;
    /* synthetic */ boolean f;
    /* synthetic */ Object g;
    /* synthetic */ Object h;
    final /* synthetic */ vpp i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vph(vpp vppVar, fcxy fcxyVar) {
        super(7, fcxyVar);
        this.i = vppVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r22v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r28v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r28v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r28v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: csyj */
    /* JADX DEBUG: Multi-variable search result rejected for r7v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02de  */
    /* JADX WARN: Type inference failed for: r9v0, types: [ajlk, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ekgb ekgbVar;
        boolean z;
        Object objB;
        final ekgb ekgbVar2;
        int i;
        ajlk ajlkVar;
        List list;
        dihq dihqVar;
        Object objF;
        boolean z2;
        ajlk ajlkVar2;
        List list2;
        int i2;
        dihq dihqVar2;
        Object dihqVar3;
        ajlk ajlkVar3;
        ajlk ajlkVar4;
        dihq dihqVar4;
        fcyl fcylVar = fcyl.a;
        int i3 = this.b;
        if (i3 == 0) {
            fctl.b(obj);
            ekgb ekgbVar3 = (ekgb) this.c;
            ?? r9 = this.d;
            ekgbVar = (ekgb) this.e;
            z = this.f;
            Object obj2 = this.g;
            Object obj3 = this.h;
            vpp vppVar = this.i;
            int i4 = (!((aqtu) vppVar.k.b()).a() ? !((cljh) obj2).b() : !((aoff) obj3).a()) ? 0 : 1;
            final ConversationId conversationIdD = r9.d();
            conversationIdD.getClass();
            if (ekgbVar3.size() == 1) {
                evtg evtgVar = ((ResolvedRecipient) fcva.X(ekgbVar3)).l().b;
                evtgVar.getClass();
                final ArrayList arrayList = new ArrayList();
                Iterator<E> it = evtgVar.iterator();
                while (it.hasNext()) {
                    vpe vpeVar = (vpe) vppVar.n.get(((anub) it.next()).d);
                    eocq eocqVar = vpeVar != null ? vpeVar.c : eocq.VIDEO_CALLING_SERVICE_TYPE_UNKNOWN;
                    if (eocqVar != null) {
                        arrayList.add(eocqVar);
                    }
                }
                final cszj cszjVar = vppVar.f;
                if (!arrayList.isEmpty()) {
                    cszjVar.a(new Supplier() { // from class: cszh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            eoco eocoVar = (eoco) eocr.a.createBuilder();
                            eocoVar.copyOnWrite();
                            eocr eocrVar = (eocr) eocoVar.instance;
                            eocrVar.d = eocp.a(3);
                            eocrVar.b |= 2;
                            eocoVar.copyOnWrite();
                            eocr eocrVar2 = (eocr) eocoVar.instance;
                            eocrVar2.a();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                eocrVar2.e.h(((eocq) it2.next()).a());
                            }
                            long jA = cszjVar.a.a(conversationIdD);
                            eocoVar.copyOnWrite();
                            eocr eocrVar3 = (eocr) eocoVar.instance;
                            eocrVar3.b |= 1;
                            eocrVar3.c = jA;
                            return (eocr) eocoVar.build();
                        }
                    });
                }
            }
            csyj csyjVar = (csyj) vppVar.c.b();
            this.c = ekgbVar3;
            this.d = r9;
            this.e = ekgbVar;
            this.g = null;
            this.f = z;
            this.a = i4;
            this.b = 1;
            objB = csyjVar.b(ekgbVar3, r9, this);
            if (objB != fcylVar) {
                ekgbVar2 = ekgbVar3;
                i = i4;
                ajlkVar = r9;
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                ajlkVar3 = (ajlk) this.c;
                fctl.b(obj);
                dihqVar3 = obj;
                dihqVar2 = (dihq) dihqVar3;
                ajlkVar4 = ajlkVar3;
                dihqVar4 = dihqVar2;
                vpp vppVar2 = this.i;
                final ConversationId conversationIdD2 = ajlkVar4.d();
                conversationIdD2.getClass();
                if (!dihqVar4.d) {
                    final cszj cszjVar2 = vppVar2.f;
                    cszjVar2.a(new Supplier() { // from class: cszf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            eoco eocoVar = (eoco) eocr.a.createBuilder();
                            eocoVar.copyOnWrite();
                            eocr eocrVar = (eocr) eocoVar.instance;
                            eocrVar.d = eocp.a(5);
                            eocrVar.b |= 2;
                            long jA = cszjVar2.a.a(conversationIdD2);
                            eocoVar.copyOnWrite();
                            eocr eocrVar2 = (eocr) eocoVar.instance;
                            eocrVar2.b |= 1;
                            eocrVar2.c = jA;
                            return (eocr) eocoVar.build();
                        }
                    });
                }
                return dihqVar4;
            }
            i = this.a;
            boolean z3 = this.f;
            Object obj4 = this.e;
            Object obj5 = this.d;
            ekgbVar2 = (ekgb) this.c;
            fctl.b(obj);
            z2 = z3;
            i2 = 1;
            objF = obj;
            list2 = obj4;
            ajlkVar2 = obj5;
            boolean z4 = i2 == i ? 0 : i2;
            if (!((Boolean) objF).booleanValue()) {
                final vpp vppVar3 = this.i;
                String string = vppVar3.j.a() ? vppVar3.a.getString(R.string.action_video_call_short_title) : vppVar3.a.getString(R.string.action_video_call);
                string.getClass();
                Context context = vppVar3.a;
                djrr djrrVar = djrr.eF;
                final ConversationId conversationIdD3 = ajlkVar2.d();
                conversationIdD3.getClass();
                fcww fcwwVar = new fcww((byte[]) null);
                if (list2.isEmpty()) {
                    String string2 = context.getString(R.string.meet_video_call);
                    string2.getClass();
                    fcwwVar.add(new dihq(string2, null, false, false, false, false, null, false, null, new fdae() { // from class: vpc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            vpp vppVar4 = vppVar3;
                            auvw.k(vppVar4.b, null, null, new vpk(vppVar4, ekgbVar2, conversationIdD3, null), 3);
                            return fctx.a;
                        }
                    }, 1006));
                }
                cczi ccziVar = csym.e;
                if (((Boolean) ccziVar.e()).booleanValue() || ((Boolean) csym.f.e()).booleanValue() || ((Boolean) csym.d.e()).booleanValue()) {
                    String string3 = ((Boolean) ccziVar.e()).booleanValue() ? context.getString(R.string.att_video_call) : ((Boolean) csym.f.e()).booleanValue() ? context.getString(R.string.amx_video_call) : ((eoth) ((asir) vppVar3.l).a.b()).a("bugle.enable_tmobile_vilte_label_as_carrier") ? context.getString(R.string.generic_carrier_video_call) : context.getString(R.string.tmobile_video_call);
                    string3.getClass();
                    fcwwVar.add(new dihq(string3, null, false, false, false, false, null, false, null, new fdae() { // from class: vpd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            vpp vppVar4 = vppVar3;
                            auvw.k(vppVar4.b, null, null, new vpl(vppVar4, ekgbVar2, conversationIdD3, null), 3);
                            return fctx.a;
                        }
                    }, 1006));
                }
                fcwwVar.addAll(list2);
                dihqVar2 = new dihq(string, djrrVar, false, false, false, z4, fcva.a(fcwwVar), false, null, new fdae() { // from class: vpf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return fctx.a;
                    }
                }, 924);
                ajlkVar4 = ajlkVar2;
            } else {
                if (list2.isEmpty()) {
                    final vpp vppVar4 = this.i;
                    final ConversationId conversationIdD4 = ajlkVar2.d();
                    conversationIdD4.getClass();
                    this.c = ajlkVar2;
                    this.d = null;
                    this.e = null;
                    this.b = 3;
                    String string4 = vppVar4.j.a() ? vppVar4.a.getString(R.string.action_video_call_short_title) : vppVar4.a.getString(R.string.action_video_call);
                    string4.getClass();
                    dihqVar3 = new dihq(string4, djrr.eF, z2, (!vppVar4.d.a() || (!z2 && vpp.d(ekgbVar2))) ? 0 : i2, false, z4, null, false, new vpi(vppVar4), new fdae() { // from class: vpb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            vpp vppVar5 = vppVar4;
                            auvw.k(vppVar5.b, null, null, new vpj(vppVar5, ekgbVar2, conversationIdD4, null), 3);
                            return fctx.a;
                        }
                    }, 464);
                    if (dihqVar3 != fcylVar) {
                        ajlkVar3 = ajlkVar2;
                        dihqVar2 = (dihq) dihqVar3;
                        ajlkVar4 = ajlkVar3;
                    }
                    return fcylVar;
                }
                vpp vppVar5 = this.i;
                String string5 = vppVar5.j.a() ? vppVar5.a.getString(R.string.action_video_call_short_title) : vppVar5.a.getString(R.string.action_video_call);
                string5.getClass();
                dihqVar2 = new dihq(string5, djrr.eF, false, false, false, z4, list2, true, null, new fdae() { // from class: vpg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return fctx.a;
                    }
                }, 796);
                ajlkVar4 = ajlkVar2;
            }
            dihqVar4 = dihqVar2;
            vpp vppVar22 = this.i;
            final ConversationId conversationIdD22 = ajlkVar4.d();
            conversationIdD22.getClass();
            if (!dihqVar4.d) {
            }
            return dihqVar4;
        }
        i = this.a;
        z = this.f;
        ekgbVar = (ekgb) this.e;
        Object obj6 = this.d;
        ekgb ekgbVar4 = (ekgb) this.c;
        fctl.b(obj);
        ajlkVar = obj6;
        ekgbVar2 = ekgbVar4;
        objB = obj;
        if (!((Boolean) objB).booleanValue()) {
            return null;
        }
        final vpp vppVar6 = this.i;
        boolean z5 = !z && vpp.d(ekgbVar2);
        final ConversationId conversationIdD5 = ajlkVar.d();
        conversationIdD5.getClass();
        if (vppVar6.i.a() && ekgbVar2.size() == 1 && !z5) {
            evtg<anub> evtgVar2 = ((ResolvedRecipient) fcva.X(ekgbVar2)).l().b;
            evtgVar2.getClass();
            ArrayList arrayList2 = new ArrayList();
            for (final anub anubVar : evtgVar2) {
                final vpe vpeVar2 = (vpe) vppVar6.n.get(anubVar.d);
                if (vpeVar2 == null) {
                    dihqVar = null;
                } else {
                    String string6 = vppVar6.a.getString(R.string.whatsapp_video_call);
                    string6.getClass();
                    dihqVar = new dihq(string6, vpeVar2.a, false, false, false, false, null, false, null, new fdae() { // from class: vpa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            vpp vppVar7 = vppVar6;
                            auvw.k(vppVar7.b, null, null, new vpm(vppVar7, anubVar, vpeVar2, conversationIdD5, null), 3);
                            return fctx.a;
                        }
                    }, 764);
                }
                if (dihqVar != null) {
                    arrayList2.add(dihqVar);
                }
            }
            list = arrayList2;
        } else {
            list = fcvo.a;
        }
        csyj csyjVar2 = (csyj) vppVar6.c.b();
        this.c = ekgbVar2;
        this.d = ajlkVar;
        this.e = list;
        this.f = z;
        this.a = i;
        this.b = 2;
        objF = csyjVar2.f(ekgbVar2, ekgbVar, ajlkVar, this);
        if (objF != fcylVar) {
            z2 = z;
            ajlkVar2 = ajlkVar;
            list2 = list;
            i2 = 1;
            if (i2 == i) {
            }
            if (!((Boolean) objF).booleanValue()) {
            }
            dihqVar4 = dihqVar2;
            vpp vppVar222 = this.i;
            final ConversationId conversationIdD222 = ajlkVar4.d();
            conversationIdD222.getClass();
            if (!dihqVar4.d) {
            }
            return dihqVar4;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fday
    public final /* bridge */ /* synthetic */ Object h(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        vph vphVar = new vph(this.i, (fcxy) obj7);
        vphVar.c = (ekgb) obj;
        vphVar.d = (ajlk) obj2;
        vphVar.e = (ekgb) obj3;
        vphVar.f = zBooleanValue;
        vphVar.g = (cljh) obj5;
        vphVar.h = (aoff) obj6;
        return vphVar.b(fctx.a);
    }
}
