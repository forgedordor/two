package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.provider.Settings;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.conversation.settings.ConversationSettingsOptionItemView;
import com.google.android.apps.messaging.conversation.settings.dataservice.SpamReportingStatus;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoData;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoProperty;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.IntFunction;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class urq implements eind {
    final /* synthetic */ uro a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public urq(uro uroVar) {
        this.a = uroVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0256  */
    @Override // defpackage.eind
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ eine a(einb einbVar) {
        BusinessInfoProperty privacyPolicyUrl;
        final bagf bagfVar = ((ConversationSettingsOptionItemView.a) einbVar).a;
        int iOrdinal = bagfVar.h.ordinal();
        uro uroVar = this.a;
        switch (iOrdinal) {
            case 8:
                BusinessInfoData businessInfoData = uroVar.b;
                privacyPolicyUrl = businessInfoData != null ? businessInfoData.getPrivacyPolicyUrl() : null;
                if (privacyPolicyUrl != null) {
                    uroVar.d(privacyPolicyUrl.getValue());
                    break;
                }
                break;
            case 9:
                BusinessInfoData businessInfoData2 = uroVar.b;
                privacyPolicyUrl = businessInfoData2 != null ? businessInfoData2.getTermsAndConditionsUrl() : null;
                if (privacyPolicyUrl != null) {
                    uroVar.d(privacyPolicyUrl.getValue());
                    break;
                }
                break;
            case 10:
                uroVar.g.d(uroVar.e.G(), "business_messaging");
                break;
            default:
                upv upvVar = (upv) uroVar.e.I().h("conversation_settings_base_fragment");
                upvVar.getClass();
                final uqc uqcVarH = upvVar.H();
                boolean z = !bagfVar.f;
                int iOrdinal2 = bagfVar.h.ordinal();
                if (iOrdinal2 == 11) {
                    SpamReportingStatus spamReportingStatus = new SpamReportingStatus(bagfVar.a(), bagfVar.k);
                    if (bagfVar.k == bvdk.SPAM_FOLDER) {
                        egpr egprVar = (egpr) uqcVarH.q.b();
                        final ParticipantsTable.BindData bindData = spamReportingStatus.a;
                        egprVar.g(new egpq(eijx.g(new Callable() { // from class: upy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                uqc uqcVar = uqcVarH;
                                return Boolean.valueOf(((cruf) uqcVar.r.b()).b(cruh.a(false, uqcVar.y, bindData.R(), csdl.b, true, true, elka.CONVERSATION_FROM_UNSPAM_ACTION, null, null, 3, 6, 2)) != null);
                            }
                        }, (Executor) uqcVarH.u.b())), uqcVarH.E);
                    } else {
                        ParticipantsTable.BindData bindData2 = spamReportingStatus.a;
                        tlh tlhVar = (tlh) uqcVarH.m.b();
                        tlm tlmVarK = tlr.k();
                        tlmVarK.d(uqcVarH.c.b ? tlq.GROUP_SPAM : tlq.SPAM);
                        tjs tjsVar = (tjs) tlmVarK;
                        tjsVar.e = 2;
                        tjsVar.b = bindData2;
                        tlmVarK.c(uqcVarH.y);
                        tjsVar.c = new tji(4);
                        tjsVar.d = tjn.a(bindData2);
                        tlmVarK.e();
                        tjsVar.f = 6;
                        tlhVar.c(tlmVarK.f());
                    }
                } else if (iOrdinal2 != 12) {
                    switch (iOrdinal2) {
                        case 0:
                            bagb bagbVar = uqcVarH.c;
                            bagbVar.d.a(bagbVar.a, Boolean.valueOf(z), null, null, null).s();
                            cqca.i("Bugle", a.r(z, "notifications enabled = "));
                            break;
                        case 1:
                            aijh aijhVar = (aijh) uqcVarH.i.b();
                            upv upvVar2 = uqcVarH.x;
                            upvVar2.startActivityForResult(aijhVar.G(upvVar2.B().getString(R.string.notification_sound_pref_title), bagfVar.d, Settings.System.DEFAULT_NOTIFICATION_URI), 1000);
                            break;
                        case 2:
                            bagb bagbVar2 = uqcVarH.c;
                            bagbVar2.d.a(bagbVar2.a, null, null, Boolean.valueOf(z), null).s();
                            cqca.i("Bugle", a.r(z, "vibration enabled = "));
                            break;
                        case 3:
                            bvdk bvdkVar = bagfVar.k;
                            ejwl.m(uqcVarH.e.l(), "Opening notification settings when conversation name is not loaded");
                            String str = uqcVarH.e.a;
                            if (craf.d) {
                                fcsu fcsuVar = uqcVarH.n;
                                uqcVarH.g = ((cqdn) fcsuVar.b()).e(uqcVarH.y);
                                cqdn cqdnVar = (cqdn) fcsuVar.b();
                                String str2 = uqcVarH.g;
                                str2.getClass();
                                boolean zI = cqdnVar.i(str2);
                                bafo bafoVarA = uqcVarH.d.a.a();
                                ParticipantsTable.BindData bindDataA = bafoVarA.a();
                                Optional optionalEmpty = (bindDataA == null || !((cmvy) bafoVarA.a.b()).j(bindDataA.V())) ? Optional.empty() : Optional.of(((alrj) bafoVarA.b.b()).t(bindDataA));
                                boolean z2 = bvdkVar != null && bvdkVar.f();
                                boolean zB = bbbe.b(uqcVarH.d.a.a().c);
                                if (!z2 && !zI) {
                                    egpr egprVar2 = (egpr) uqcVarH.q.b();
                                    cqdn cqdnVar2 = (cqdn) fcsuVar.b();
                                    Optional optional = optionalEmpty;
                                    ConversationId conversationId = uqcVarH.z;
                                    alqm alqmVar = (alqm) optional.orElse(null);
                                    String str3 = uqcVarH.g;
                                    str3.getClass();
                                    egprVar2.g(new egpq(cqdnVar2.b(conversationId, str, alqmVar, str3, zB)), uqcVarH.I);
                                    break;
                                } else {
                                    uqcVarH.a(str);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            ((aijh) uqcVarH.i.b()).C(uqcVarH.x.G());
                            break;
                        case 5:
                            bagb bagbVar3 = uqcVarH.c;
                            bagbVar3.d.a(bagbVar3.a, null, null, null, Integer.valueOf(z ? 1 : 0)).s();
                            cqca.i("Bugle", a.r(z, "xms sending enabled = "));
                            break;
                        case 6:
                            if (((bvur) uqcVarH.k.b()).m()) {
                                ParticipantsTable.BindData bindData3 = bagfVar.j;
                                bindData3.getClass();
                                fcsu fcsuVar2 = uqcVarH.h;
                                final String strR = bindData3.R();
                                Conversation conversationA = ((ajln) fcsuVar2.b()).a(new BugleConversationId(uqcVarH.y), ajlm.MINIMAL);
                                egpr egprVar3 = (egpr) uqcVarH.q.b();
                                final uqf uqfVar = (uqf) uqcVarH.H.b();
                                egprVar3.h(egpq.a(conversationA.h().b().h(new ejvr() { // from class: uqd
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        aoer aoerVarH = ((ajlk) obj).h();
                                        aoerVarH.getClass();
                                        aubq aubqVar = (aubq) aoerVarH.o().flatMap(new Function() { // from class: uqe
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                return ((alqm) obj2).e();
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).orElseThrow();
                                        fcsu fcsuVar3 = uqfVar.b;
                                        fcsuVar3.getClass();
                                        int iD = ((crny) fcsuVar3.b()).h(aoerVarH.b()).d() + 1;
                                        ahch ahchVar = (ahch) ahci.a.createBuilder();
                                        ahchVar.copyOnWrite();
                                        ahci ahciVar = (ahci) ahchVar.instance;
                                        String str4 = strR;
                                        str4.getClass();
                                        ahciVar.b |= 2;
                                        ahciVar.d = str4;
                                        ahchVar.copyOnWrite();
                                        ahci ahciVar2 = (ahci) ahchVar.instance;
                                        aubqVar.getClass();
                                        ahciVar2.c = aubqVar;
                                        ahciVar2.b |= 1;
                                        ahcy ahcyVar = (ahcy) ahcz.a.createBuilder();
                                        int iA = aoerVarH.a();
                                        ahcyVar.copyOnWrite();
                                        ahcz ahczVar = (ahcz) ahcyVar.instance;
                                        ahczVar.b |= 2;
                                        ahczVar.d = iA;
                                        String strR2 = aoerVarH.r();
                                        ahcyVar.copyOnWrite();
                                        ahcz ahczVar2 = (ahcz) ahcyVar.instance;
                                        ahczVar2.b |= 4;
                                        ahczVar2.e = strR2;
                                        ahcyVar.copyOnWrite();
                                        ahcz ahczVar3 = (ahcz) ahcyVar.instance;
                                        ahczVar3.b |= 1;
                                        ahczVar3.c = iD;
                                        ahcz ahczVar4 = (ahcz) ahcyVar.build();
                                        ahchVar.copyOnWrite();
                                        ahci ahciVar3 = (ahci) ahchVar.instance;
                                        ahczVar4.getClass();
                                        ahciVar3.e = ahczVar4;
                                        ahciVar3.b |= 4;
                                        return ahchVar.build();
                                    }
                                }, uqfVar.a)), new egpo(null), uqcVarH.G);
                                break;
                            }
                            break;
                        case 7:
                            ParticipantsTable.BindData bindDataA2 = bagfVar.a();
                            if (bindDataA2 != null && bindDataA2.X()) {
                                ((egpr) uqcVarH.q.b()).h(egpq.b(((urw) uqcVarH.o.b()).c(uqcVarH.y, bindDataA2)), new egpo(bindDataA2), uqcVarH.F);
                                return eine.a;
                            }
                            cqca.i("Bugle", "asking user to confirm blocking ".concat(String.valueOf(cqcv.b(((bbcc) uqcVarH.v.b()).a(bindDataA2, true)))));
                            tlh tlhVar2 = (tlh) uqcVarH.m.b();
                            tlm tlmVarK2 = tlr.k();
                            tlmVarK2.d(tlq.BLOCK);
                            tjs tjsVar2 = (tjs) tlmVarK2;
                            tjsVar2.e = 2;
                            tjsVar2.b = bindDataA2;
                            tlmVarK2.c(uqcVarH.y);
                            tjsVar2.c = new tji(4);
                            tjsVar2.d = tjn.a(bindDataA2);
                            tlmVarK2.e();
                            tjsVar2.f = 6;
                            tlhVar2.c(tlmVarK2.f());
                            break;
                            break;
                        default:
                            cqaz.c("Unsupported conversation setting item id: ".concat(String.valueOf(String.valueOf(bagfVar.h))));
                            break;
                    }
                } else {
                    upv upvVar3 = uqcVarH.x;
                    upvVar3.getClass();
                    Context contextZ = upvVar3.z();
                    if (bagfVar.m.isEmpty() || bagfVar.l.isEmpty()) {
                        ((eksl) ((eksl) uqc.b.j()).h("com/google/android/apps/messaging/conversation/settings/ConversationSettingsBaseFragmentPeer", "handleOptionsItemViewClicked", 518, "ConversationSettingsBaseFragmentPeer.java")).q("Cannot show SIM picker, self identities not available");
                    } else {
                        iu iuVar = new iu(contextZ);
                        iuVar.e(R.string.info_and_options_change_active_sim);
                        iuVar.h((CharSequence[]) Collection.EL.stream((ekgb) bagfVar.l.get()).map(new Function() { // from class: upz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((aoer) obj).q();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).toArray(new IntFunction() { // from class: uqa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.IntFunction
                            public final Object apply(int i) {
                                cqce cqceVar = uqc.a;
                                return new String[i];
                            }
                        }), ((ekgb) bagfVar.l.get()).indexOf(bagfVar.m.get()), new DialogInterface.OnClickListener() { // from class: uqb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                uqc uqcVar = uqcVarH;
                                ((egzh) uqcVar.w.b()).a(((ajln) uqcVar.h.b()).x(uqcVar.z, (aoer) ((ekgb) bagfVar.l.get()).get(i)), "OPTIONS_LIST_KEY");
                                dialogInterface.dismiss();
                            }
                        });
                        iuVar.a();
                    }
                }
                return eine.a;
        }
        return eine.a;
    }
}
