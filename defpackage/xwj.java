package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xwj implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ xwm b;
    final /* synthetic */ fdae c;
    final /* synthetic */ fduf d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xwj(fdpm fdpmVar, xwm xwmVar, fdae fdaeVar, fduf fdufVar) {
        this.a = fdpmVar;
        this.b = xwmVar;
        this.c = fdaeVar;
        this.d = fdufVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xwi xwiVar;
        int i;
        Instant instantO;
        if (fcxyVar instanceof xwi) {
            xwiVar = (xwi) fcxyVar;
            int i2 = xwiVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xwiVar.b = i2 - Integer.MIN_VALUE;
            } else {
                xwiVar = new xwi(this, fcxyVar);
            }
        }
        Object obj2 = xwiVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = xwiVar.b;
        if (i3 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            final ajlt ajltVar = (ajlt) obj;
            xyz xyzVar = null;
            if (ajltVar != null) {
                xwm xwmVar = this.b;
                final fdae fdaeVar = this.c;
                xwl xwlVar = new xwl(this.d, fdaeVar);
                ajmc ajmcVarD = ajltVar.d();
                boolean z = ajmcVarD instanceof ajlr;
                final xyy xyyVar = xwmVar.b;
                String strX = z ? ((ajlr) ajmcVarD).a().x(true) : ajmcVarD instanceof ajmq ? xyyVar.a.getString(R.string.message_metatext_sent_by_you) : null;
                Object objB = xyyVar.c.b();
                objB.getClass();
                ajlt ajltVar2 = true != ((Boolean) objB).booleanValue() ? null : ajltVar;
                if (ajltVar2 == null || (instantO = ykm.c(ajltVar2)) == null) {
                    instantO = ajltVar.o();
                }
                String string = ((cqjk) xyyVar.e.a()).d(instantO.toEpochMilli()).toString();
                fcww fcwwVar = new fcww((byte[]) null);
                Context context = xyyVar.a;
                djrr djrrVar = djrr.aO;
                String string2 = context.getString(R.string.save);
                string2.getClass();
                fcwwVar.add(new dpov(djrrVar, string2, new fdae() { // from class: xyk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ((vmg) xyyVar.f.a()).e(fcva.b(ajltVar));
                        return fctx.a;
                    }
                }));
                djrr djrrVar2 = djrr.aG;
                String string3 = context.getString(R.string.action_delete);
                string3.getClass();
                fcwwVar.add(new dpov(djrrVar2, string3, new fdae() { // from class: xyp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() throws Resources.NotFoundException {
                        ajlt ajltVar3 = ajltVar;
                        fdae fdaeVar2 = fdaeVar;
                        xyy xyyVar2 = xyyVar;
                        if (xyyVar2.d.a()) {
                            xyyVar2.a().f(fcva.b(ajltVar3), fdaeVar2);
                        } else {
                            xyyVar2.a().e(fcva.b(ajltVar3), false, fdaeVar2);
                        }
                        return fctx.a;
                    }
                }));
                if (ajltVar.u()) {
                    djrr djrrVar3 = djrr.bo;
                    String string4 = context.getString(R.string.message_context_menu_forward_message);
                    string4.getClass();
                    fcwwVar.add(new dpov(djrrVar3, string4, new fdae() { // from class: xyq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ((vjg) xyyVar.h.a()).c(ajltVar);
                            return fctx.a;
                        }
                    }));
                }
                if (vmw.d(ajltVar) && vmw.e(ajltVar.g())) {
                    djrr djrrVar4 = djrr.dH;
                    String string5 = context.getString(R.string.action_share);
                    string5.getClass();
                    fcwwVar.add(new dpov(djrrVar4, string5, new fdae() { // from class: xyr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ((vmv) xyyVar.i.a()).d(ajltVar);
                            return fctx.a;
                        }
                    }));
                }
                if (cqbe.a != elvg.GO_BUILD && vmx.a(ajltVar)) {
                    if (ajltVar.z()) {
                        djrr djrrVar5 = djrr.dX;
                        String string6 = context.getString(R.string.unstar_action);
                        string6.getClass();
                        fcwwVar.add(new dpov(djrrVar5, string6, new fdae() { // from class: xyt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                xyyVar.b().R(ajltVar.b(), 5);
                                return fctx.a;
                            }
                        }));
                    } else {
                        djrr djrrVar6 = djrr.dV;
                        String string7 = context.getString(R.string.star_action);
                        string7.getClass();
                        fcwwVar.add(new dpov(djrrVar6, string7, new fdae() { // from class: xys
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                xyyVar.b().Q(ajltVar.b(), 5);
                                return fctx.a;
                            }
                        }));
                    }
                }
                if (!(xyyVar.b instanceof PenpalBotConversationId) || !(ajltVar.d() instanceof ajlr)) {
                    djrr djrrVar7 = djrr.bS;
                    String string8 = context.getString(R.string.message_context_menu_view_details);
                    string8.getClass();
                    fcwwVar.add(new dpov(djrrVar7, string8, new fdae() { // from class: xyu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ((vij) xyyVar.g.a()).c(ajltVar);
                            return fctx.a;
                        }
                    }));
                }
                xyzVar = new xyz(strX, string, fcva.a(fcwwVar), xwlVar);
                i = 1;
            } else {
                i = 1;
            }
            xwiVar.b = i;
            if (fdpmVar.fO(xyzVar, xwiVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
