package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import defpackage.bbbd;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csbu extends fcyz implements fdat {
    final /* synthetic */ csby a;
    final /* synthetic */ ConversationIdType b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csbu(csby csbyVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = csbyVar;
        this.b = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csbu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        axcy axcyVarE;
        final ParticipantsTable.BindData bindDataA;
        fctl.b(obj);
        eieu eieuVarA = eiiy.a("CarrierSpamReporter#reportSmsSpam");
        csby csbyVar = this.a;
        try {
            ekgb ekgbVarY = ((baxe) csbyVar.f.b()).Y(this.b, 0);
            if (ekgbVarY.isEmpty()) {
                ekrw ekrwVarH = csby.a.h();
                ekrwVarH.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter$reportSmsSpam$1", "invokeSuspend", 104, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: No last message to report as spam.");
                fctx fctxVar = fctx.a;
                fczl.a(eieuVarA, null);
                return fctxVar;
            }
            ekgbVarY.getClass();
            Object objX = fcva.X(ekgbVarY);
            objX.getClass();
            MessageCoreData messageCoreData = (MessageCoreData) objX;
            SelfIdentityId selfIdentityIdV = messageCoreData.v();
            int iE = Integer.MIN_VALUE;
            if (selfIdentityIdV != null && (axcyVarE = ((bbdl) csbyVar.k.b()).e(selfIdentityIdV)) != null) {
                iE = axcyVarE.e();
            }
            Context context = csbyVar.d;
            int i = bbbd.a;
            String strI = ((bbbd.a) cqtf.a(bbbd.a.class)).cv().a(iE).i();
            if (TextUtils.isEmpty(strI)) {
                bindDataA = null;
            } else {
                Resources resources = context.getResources();
                String[] strArr = ParticipantsTable.a;
                brvq brvqVar = new brvq();
                bbbd.s(brvqVar);
                brvqVar.T(-2);
                brvqVar.S(-1);
                brvqVar.R(strI);
                brvqVar.I(strI);
                brvqVar.q(resources.getString(R.string.spam_reporting_from));
                brvqVar.u(resources.getString(R.string.spam_reporting_from));
                brvqVar.t(null);
                brvqVar.N(null);
                brvqVar.l(-1L);
                brvqVar.D(null);
                brvqVar.e(false);
                brvqVar.U(0);
                brvqVar.V(null);
                bindDataA = brvqVar.a();
            }
            if (bindDataA == null) {
                ekrw ekrwVarH2 = csby.a.h();
                ekrwVarH2.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportMessage", 118, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: No spam reporting number.");
            } else {
                fcsu fcsuVar = csbyVar.l;
                alqm alqmVarQ = ((alrj) fcsuVar.b()).q(bindDataA);
                if (alqmVarQ.n() != null) {
                    final fdae fdaeVar = new fdae() { // from class: csbl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ekrg ekrgVar = csby.a;
                            baqz baqzVarZ = bara.z();
                            baqzVarZ.x(new cnqj());
                            baqzVarZ.f(bvdk.SPAM_FOLDER);
                            baqzVarZ.p(ekgb.r(bindDataA));
                            baqzVarZ.k(false);
                            baqzVarZ.l(false);
                            return baqzVarZ.y();
                        }
                    };
                    bojh bojhVarA = ((avpc) csbyVar.h.b()).a(alqmVarQ, new fcsu() { // from class: csbm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fcsu
                        public final Object b() {
                            ekrg ekrgVar = csby.a;
                            return fdaeVar.invoke();
                        }
                    });
                    ConversationIdType conversationIdTypeC = bojhVarA != null ? bojhVarA.C() : null;
                    if (conversationIdTypeC == null) {
                        ekrw ekrwVarJ = csby.a.j();
                        ekrwVarJ.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportMessage", 152, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: Failed to create spam reporting conversation.");
                    } else {
                        ekrg ekrgVar = csby.a;
                        ekrw ekrwVarH3 = ekrgVar.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH3.X(ekrzVar, "BugleSpam");
                        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportMessage", 158, "CarrierSpamReporter.kt")).D("CarrierSpamReporter: forwarding the contents of messageId: %s to carrier spam reporting number: %s", cqcv.b(messageCoreData.C().b()), cqcv.b(bindDataA.T()));
                        ParticipantsTable.BindData bindDataB = ((bbca) csbyVar.g.b()).b(messageCoreData.aB());
                        if (bindDataB == null) {
                            ekrw ekrwVarJ2 = ekrgVar.j();
                            ekrwVarJ2.X(ekrzVar, "BugleSpam");
                            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportMessage", 174, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: failed to report spammer, couldn't find existing participant");
                        } else {
                            String strO = ((alrj) fcsuVar.b()).q(bindDataB).o();
                            if (strO.length() == 0) {
                                ekrw ekrwVarJ3 = ekrgVar.j();
                                ekrwVarJ3.X(ekrzVar, "BugleSpam");
                                ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportMessage", 186, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: failed to report spammer to carrier as the spam message had an empty ComparableDestination");
                            } else {
                                csca cscaVar = (csca) csbyVar.i.b();
                                SelfIdentityId selfIdentityIdV2 = messageCoreData.v();
                                synchronized (cscaVar.i) {
                                    ContentObserver contentObserver = cscaVar.j;
                                    if (contentObserver != null) {
                                        cscaVar.a(contentObserver);
                                    }
                                    cscaVar.k = cscaVar.f.f().toEpochMilli();
                                    csbz csbzVar = new csbz(cscaVar, conversationIdTypeC, selfIdentityIdV2, strO);
                                    Context context2 = cscaVar.d;
                                    context2.getContentResolver().registerContentObserver(bace.b(context2, conversationIdTypeC), true, csbzVar);
                                    cscaVar.j = csbzVar;
                                }
                                ((aypg) csbyVar.e.b()).d(((bveg) csbyVar.j.b()).f(conversationIdTypeC, messageCoreData.v(), messageCoreData.as()), true, bvdk.SPAM_FOLDER).z();
                            }
                        }
                    }
                }
            }
            fczl.a(eieuVarA, null);
            return fctx.a;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csbu(this.a, this.b, fcxyVar);
    }
}
