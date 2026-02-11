package defpackage;

import android.content.res.Resources;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.time.Instant;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anln implements anmk {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/status/OutgoingCompleteStatusHandler");
    public final eosd a;
    public final eigp b;
    private final cogw d;
    private final Long e;
    private final ahjy f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anln(cogw cogwVar, ahjy ahjyVar, eosd eosdVar, eigp eigpVar) {
        cogwVar.getClass();
        ahjyVar.getClass();
        eosdVar.getClass();
        eigpVar.getClass();
        this.d = cogwVar;
        this.f = ahjyVar;
        this.a = eosdVar;
        this.b = eigpVar;
        this.e = (Long) anpo.b.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final anla c(String str, MessagesTable.BindData bindData, ajts ajtsVar) {
        int iM = bindData.m();
        return new anla(str, 1, iM == 3, bindData.m() == 3 && !ajtsVar.S(), false, e(bindData), false, false, false, 464);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String d(Resources resources, MessagesTable.BindData bindData, int i) throws Resources.NotFoundException {
        String string = resources.getString(i);
        string.getClass();
        ekrd ekrdVar = (ekrd) c.h().h("com/google/android/apps/messaging/shared/api/messaging/message/status/OutgoingCompleteStatusHandler", "getAndLogString", 175, "OutgoingCompleteStatusHandler.kt");
        Object objE = bindData.E();
        if (objE == null) {
            objE = -1;
        }
        ekrdVar.D("Message with id %x has status %s", objE, string);
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean e(MessagesTable.BindData bindData) {
        bvdn bvdnVarL = bindData.L();
        if (bvdnVarL == null) {
            bvdnVarL = bvdn.UNKNOWN;
        }
        return bvdnVarL == bvdn.CFS_AUTO_FALLBACK_ON_OUTGOING_FAILURE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean f(MessagesTable.BindData bindData, ajts ajtsVar) {
        Instant instantJ = ajtsVar.J();
        return bindData.m() == 3 && bindData.s() != 14 && instantJ != null && Instant.ofEpochMilli(bindData.z()).isAfter(instantJ);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    @Override // defpackage.anmk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final anlb a(Resources resources, MessagesTable.BindData bindData, ekgb ekgbVar, andw andwVar, ancl anclVar, ajts ajtsVar) throws Resources.NotFoundException {
        ajts ajtsVar2;
        boolean z;
        String str;
        String strD;
        resources.getClass();
        bindData.getClass();
        ekgbVar.getClass();
        andwVar.getClass();
        anclVar.getClass();
        ajtsVar.getClass();
        int iM = bindData.m();
        if (bindData.m() != 3 || ajtsVar.S()) {
            ajtsVar2 = ajtsVar;
            z = false;
        } else {
            ajtsVar2 = ajtsVar;
            z = true;
        }
        if (!f(bindData, ajtsVar2)) {
            str = null;
            if (bindData.m() == 3 && !ajtsVar2.S() && ajtsVar2.P()) {
                Instant instantOfEpochMilli = Instant.ofEpochMilli(this.d.f().toEpochMilli());
                Object objE = anpo.b.e();
                objE.getClass();
                if (instantOfEpochMilli.minusMillis(((Number) objE).longValue()).isAfter(Instant.ofEpochMilli(bindData.z()))) {
                    strD = d(resources, bindData, R.string.mapi_message_status_not_delivered_yet);
                }
            }
            return new anla(str, 1, iM != 3, z, false, e(bindData), false, false, false, 464);
        }
        strD = d(resources, bindData, R.string.mapi_message_status_recipient_offline);
        str = strD;
        return new anla(str, 1, iM != 3, z, false, e(bindData), false, false, false, 464);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anmk
    public final anpj b(final Resources resources, final MessagesTable.BindData bindData, ekgb ekgbVar, andw andwVar, ancl anclVar, final ajts ajtsVar) {
        resources.getClass();
        bindData.getClass();
        ekgbVar.getClass();
        andwVar.getClass();
        anclVar.getClass();
        ajtsVar.getClass();
        if (f(bindData, ajtsVar)) {
            return new anpk(c(d(resources, bindData, R.string.mapi_message_status_recipient_offline), bindData, ajtsVar));
        }
        if (bindData.m() != 3 || ajtsVar.S() || !ajtsVar.P()) {
            return new anpk(c(null, bindData, ajtsVar));
        }
        final long jLongValue = this.e.longValue() - (this.d.f().toEpochMilli() - bindData.z());
        if (jLongValue <= 0) {
            return new anpk(c(d(resources, bindData, R.string.mapi_message_status_not_delivered_yet), bindData, ajtsVar));
        }
        anla anlaVarC = c(null, bindData, ajtsVar);
        final fdae fdaeVar = new fdae() { // from class: anlk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                MessagesTable.BindData bindData2 = bindData;
                return anln.c(anln.d(resources, bindData2, R.string.mapi_message_status_not_delivered_yet), bindData2, ajtsVar);
            }
        };
        final fdci fdciVar = new fdci();
        anoz anozVarA = this.f.a(new fdap() { // from class: anll
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                final anoz anozVar = (anoz) obj;
                anozVar.getClass();
                final anln anlnVar = this;
                final fdae fdaeVar2 = fdaeVar;
                fdciVar.a = anlnVar.a.schedule(new Runnable() { // from class: anlj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        eigp eigpVar = anlnVar.b;
                        anoz anozVar2 = anozVar;
                        fdae fdaeVar3 = fdaeVar2;
                        eieh eiehVarA = eigpVar.a("OutgoingCompleteStatusHandler::delayedStatus");
                        try {
                            anozVar2.d(fdaeVar3.invoke());
                            fczl.a(eiehVarA, null);
                        } finally {
                        }
                    }
                }, jLongValue, TimeUnit.MILLISECONDS);
                return fctx.a;
            }
        }, new fdap() { // from class: anlm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((anoz) obj).getClass();
                fdci fdciVar2 = fdciVar;
                eosb eosbVar = (eosb) fdciVar2.a;
                if (eosbVar != null) {
                    eosbVar.cancel(false);
                }
                fdciVar2.a = null;
                return fctx.a;
            }
        });
        anozVarA.d(anlaVarC);
        return anozVarA;
    }
}
