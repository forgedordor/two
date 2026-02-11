package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ConversationNotificationSettingsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public abstract class acyx {

    /* compiled from: PG */
    public interface a {
        ajsn J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static acyx aj(final adtz adtzVar, cogw cogwVar) {
        ezgd ezgdVarK;
        bnfk bnfkVar;
        long jK;
        long jLongValue;
        cins cinsVar;
        adtzVar.aA(30, "_id");
        MessageIdType messageIdType = adtzVar.A;
        adtzVar.aA(5, "preview_content_type");
        String str = adtzVar.e;
        adtzVar.aA(4, "preview_uri");
        Uri uri = adtzVar.d;
        adtzVar.aA(2, "snippet_text");
        admy admyVar = new admy(messageIdType, str, uri, adtzVar.b, adtzVar.d());
        if (agkj.a(adtzVar) == 2) {
            bqbg[] bqbgVarArr = (bqbg[]) adtzVar.aH("nudge_classification", new bqbg[0]);
            ezgdVarK = bqbgVarArr.length == 1 ? bqbgVarArr[0].k() : null;
        }
        if (agkj.a(adtzVar) == 3) {
            bnfk[] bnfkVarArr = (bnfk[]) adtzVar.aH("conversation_classification_type", new bnfk[0]);
            bnfkVar = bnfkVarArr.length == 1 ? bnfkVarArr[0] : null;
        }
        if (agkj.a(adtzVar) == 4) {
            List listAsList = Arrays.asList((bthb[]) adtzVar.aH("reminder_nudge", new bthb[0]));
            listAsList.getClass();
            cogwVar.getClass();
            if (listAsList.isEmpty()) {
                jK = 0;
            } else {
                Iterator it = listAsList.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                bthb bthbVar = (bthb) it.next();
                jK = bthbVar.k() < cogwVar.f().toEpochMilli() ? bthbVar.k() : 0L;
                while (it.hasNext()) {
                    bthb bthbVar2 = (bthb) it.next();
                    long jK2 = bthbVar2.k() < cogwVar.f().toEpochMilli() ? bthbVar2.k() : 0L;
                    if (jK < jK2) {
                        jK = jK2;
                    }
                }
            }
        }
        acyr acyrVar = new acyr();
        long jD = adtzVar.d();
        if (czwc.b() && jK != 0) {
            acyrVar.B = Optional.of(Long.valueOf(jK));
        } else if (bnfkVar != null && bnfkVar.n() == aukf.CONVERSATION_CLASSIFICATION_TYPE_BIRTHDAY) {
            cogwVar.getClass();
            acyrVar.B = Optional.of(Long.valueOf(Math.max(tep.a(cogwVar), jD)));
        } else if (ezgdVarK != null) {
            cogwVar.getClass();
            if (((Boolean) ((cczi) agki.a.get()).e()).booleanValue()) {
                Long l = (Long) crbf.Z.e();
                Long l2 = (Long) agki.b.e();
                l.getClass();
                long jLongValue2 = jD + l.longValue();
                long epochMilli = cogwVar.f().toEpochMilli() - jLongValue2;
                l2.getClass();
                jLongValue = jLongValue2 + ((epochMilli / l2.longValue()) * l2.longValue());
            } else {
                Object objE = crbf.Z.e();
                objE.getClass();
                jLongValue = jD + ((Number) objE).longValue();
            }
            acyrVar.B = Optional.of(Long.valueOf(jLongValue));
        }
        boolean zEquals = cdsz.a() ? TextUtils.equals(adtzVar.az("conversation_contains_matrix_participant"), "1") : false;
        if (aptn.a()) {
            brns brnsVar = (brns) adtzVar.ax("parental_approval_join_tag", brns.class);
            akbk akbkVarK = brnsVar == null ? akbk.b : brnsVar.k();
            acyrVar.o(akbkVarK == akbk.b ? akbl.b : akbl.c);
            acyrVar.C = new akbj(akbkVarK);
        } else {
            acyrVar.o(((brns[]) adtzVar.aH("parental_approval_join_tag", new brns[0])).length > 0 ? akbl.c : akbl.b);
            acyrVar.C = new akbj();
        }
        if (!arps.a()) {
            acyrVar.c(cgrc.b);
        } else if (arps.a()) {
            String[] strArr = ConversationNotificationSettingsTable.a;
            ConversationNotificationSettingsTable.BindData bindData = adtzVar.aF("conversation_notification_settings_table") ? (ConversationNotificationSettingsTable.BindData) adtzVar.ax("conversation_notification_settings_table", ConversationNotificationSettingsTable.BindData.class) : null;
            if (!arps.a() || bindData == null) {
                acyrVar.c(cgrc.b);
            } else {
                cgra cgraVarK = bindData.k();
                cgrc cgrcVarM = bindData.m();
                if (cgraVarK != cgra.e && cogwVar.f().isAfter(bindData.n())) {
                    acyrVar.c(cgrc.b);
                } else {
                    acyrVar.c(cgrcVarM);
                }
            }
        }
        adtzVar.aA(47, "display_name");
        acyrVar.p = adtzVar.Q;
        adtzVar.aA(46, "first_name");
        acyrVar.n = adtzVar.P;
        adtzVar.aA(45, "full_name");
        acyrVar.o = adtzVar.O;
        adtzVar.aA(24, "has_ea2p_bot_recipient");
        boolean z = adtzVar.v;
        acyrVar.l(ao(adtzVar.e(), adtzVar.f(), z));
        acyrVar.g(zEquals);
        adtzVar.aA(11, "archive_status");
        acyrVar.b(adtzVar.k);
        adtzVar.aA(48, "content_type");
        acyrVar.a = adtzVar.R;
        adtzVar.aA(22, "conv_type");
        acyrVar.d(adtzVar.t);
        adtzVar.aA(41, "display_destination");
        acyrVar.d = adtzVar.L;
        adtzVar.aA(10, "draft_preview_content_type");
        acyrVar.e = adtzVar.j;
        adtzVar.aA(9, "draft_preview_uri");
        acyrVar.f = adtzVar.i;
        adtzVar.aA(7, "draft_snippet_text");
        acyrVar.g = adtzVar.g;
        adtzVar.aA(8, "draft_subject_text");
        acyrVar.h = adtzVar.h;
        adtzVar.aA(43, "first_name");
        acyrVar.i = adtzVar.N;
        adtzVar.aA(42, "full_name");
        acyrVar.j = adtzVar.M;
        acyrVar.h(z);
        acyrVar.i(adtzVar.e());
        adtzVar.aA(13, "icon");
        acyrVar.k = adtzVar.l;
        acyrVar.l = admyVar.a;
        adtzVar.aA(23, "IS_ENTERPRISE");
        acyrVar.j(adtzVar.u);
        adtzVar.aA(1, "name");
        acyrVar.m = adtzVar.a;
        adtzVar.aA(17, "notification_enabled");
        acyrVar.n(adtzVar.o);
        adtzVar.aA(16, "participant_count");
        acyrVar.p(adtzVar.n);
        adtzVar.aA(25, "participant_display_destination");
        acyrVar.q = adtzVar.w;
        adtzVar.aA(14, "participant_lookup_key");
        acyrVar.r = adtzVar.m;
        acyrVar.s = adtzVar.f();
        acyrVar.t = admyVar.b;
        acyrVar.u = admyVar.c;
        adtzVar.aA(33, "message_protocol");
        acyrVar.r(adtzVar.D);
        adtzVar.aA(37, "raw_status");
        acyrVar.s(adtzVar.H);
        adtzVar.aA(20, "rcs_session_id");
        acyrVar.u(adtzVar.r);
        adtzVar.aA(35, "read");
        acyrVar.v(adtzVar.F);
        adtzVar.aA(32, "received_timestamp");
        acyrVar.w(adtzVar.C);
        adtzVar.aA(31, "sent_timestamp");
        acyrVar.x(adtzVar.B);
        adtzVar.aA(26, "rcs_session_allows_revocation");
        acyrVar.t(adtzVar.x);
        adtzVar.aA(6, "show_draft");
        acyrVar.y(adtzVar.f);
        adtzVar.aA(38, "sms_error_code");
        acyrVar.z(adtzVar.I);
        adtzVar.aA(39, "sms_error_desc_map_name");
        acyrVar.v = adtzVar.J;
        adtzVar.aA(36, "sms_priority");
        acyrVar.A(adtzVar.G);
        acyrVar.w = admyVar.d;
        acyrVar.B(admyVar.e);
        adtzVar.aA(34, "message_status");
        acyrVar.D(adtzVar.E);
        adtzVar.aA(40, "sub_id");
        acyrVar.E(adtzVar.K);
        adtzVar.aA(3, "subject_text");
        acyrVar.x = adtzVar.c;
        adtzVar.aA(49, "trigger_time");
        acyrVar.F(adtzVar.S);
        adtzVar.getClass();
        acyrVar.y = new Function() { // from class: acyv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return adtzVar.az((String) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        };
        adtzVar.aA(50, "pin_status");
        acyrVar.q(adtzVar.T);
        acyrVar.z = ezgdVarK;
        acyrVar.A = bnfkVar != null ? bnfkVar.n() : null;
        adtzVar.aA(19, "source_type");
        acyrVar.C(adtzVar.q);
        adtzVar.aA(27, "marked_as_unread");
        acyrVar.m(adtzVar.y);
        acyrVar.G(adtzVar.aG("unread_message_count") ? Integer.parseInt(adtzVar.az("unread_message_count")) : 0);
        adtzVar.aA(21, "join_state");
        acyrVar.k(adtzVar.s);
        if (eotp.a("bugle.enable_mms_group_upgrade_ui_home_screen", "bugle")) {
            adtzVar.aA(28, "mms_group_upgrade_status");
            cinsVar = adtzVar.z;
        } else {
            cinsVar = cins.a;
        }
        acyrVar.e(cinsVar);
        adtzVar.aA(18, "include_email_addr");
        acyrVar.f(adtzVar.p);
        return acyrVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static acyx ak(bcut bcutVar) {
        boolean z;
        acyr acyrVar = new acyr();
        acyrVar.B = Optional.empty();
        acyrVar.g(false);
        try {
        } catch (IllegalArgumentException e) {
            Log.e("ConversationListBindData", "caught error checking for matrix participant", e);
        }
        if (cdsz.a()) {
            z = TextUtils.equals(bcutVar.de("conversation_contains_matrix_participant"), "1");
        }
        ConversationIdType conversationIdTypeU = bcutVar.u();
        String strL = bcutVar.L();
        boolean zQ = bcutVar.Q();
        acyrVar.o(bcutVar.t().b() ? akbl.b : akbl.c);
        boolean zW = bcutVar.W();
        acyrVar.l(ao(conversationIdTypeU, strL, zQ));
        acyrVar.g(z);
        acyrVar.b(bcutVar.w());
        acyrVar.a = bcutVar.y();
        acyrVar.b = bcutVar.P();
        acyrVar.c = bcutVar.s();
        acyrVar.d(bcutVar.c());
        acyrVar.d = bcutVar.z();
        acyrVar.e = bcutVar.A();
        acyrVar.f = bcutVar.q();
        acyrVar.g = bcutVar.B();
        acyrVar.h = bcutVar.C();
        acyrVar.i = bcutVar.E();
        acyrVar.j = bcutVar.G();
        acyrVar.h(zQ);
        acyrVar.i(bcutVar.u());
        acyrVar.k = bcutVar.H();
        acyrVar.l = bcutVar.v();
        acyrVar.j(bcutVar.R());
        acyrVar.m = bcutVar.I();
        acyrVar.n = bcutVar.D();
        acyrVar.o = bcutVar.F();
        acyrVar.n(bcutVar.T());
        acyrVar.p(bcutVar.e());
        acyrVar.q = bcutVar.J();
        acyrVar.r = bcutVar.K();
        acyrVar.s = bcutVar.L();
        acyrVar.t = bcutVar.y();
        acyrVar.u = bcutVar.r();
        acyrVar.r(bcutVar.f());
        acyrVar.s(bcutVar.g());
        acyrVar.u(bcutVar.m());
        acyrVar.v(bcutVar.V());
        acyrVar.w(bcutVar.n());
        acyrVar.x(bcutVar.o());
        acyrVar.t(bcutVar.U());
        acyrVar.y(zW);
        acyrVar.z(bcutVar.h());
        acyrVar.v = bcutVar.M();
        acyrVar.A(bcutVar.i());
        acyrVar.w = bcutVar.O();
        acyrVar.B(bcutVar.n());
        acyrVar.D(bcutVar.k());
        acyrVar.E(bcutVar.l());
        acyrVar.x = bcutVar.N();
        acyrVar.F(bcutVar.p());
        acyrVar.y = new Function() { // from class: acyt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return null;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        };
        acyrVar.q(false);
        acyrVar.z = null;
        acyrVar.A = null;
        acyrVar.C(bcutVar.j());
        acyrVar.m(bcutVar.S());
        acyrVar.G(bcutVar.dk("unread_message_count") ? Integer.parseInt(bcutVar.de("unread_message_count")) : 0);
        acyrVar.k(bcutVar.d());
        acyrVar.e(cins.a);
        acyrVar.f(false);
        acyrVar.C = new akbj();
        acyrVar.c(cgrc.b);
        return acyrVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ejxr ao(final ConversationIdType conversationIdType, final String str, final boolean z) {
        final a aVar = (a) cqtf.a(a.class);
        return ejxx.a(new ejxr() { // from class: acyu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return aVar.J().a(conversationIdType, str, z);
            }
        });
    }

    public abstract cins A();

    public abstract ejxr B();

    public abstract ezgd C();

    public abstract Optional D();

    public abstract String E();

    public abstract String F();

    public abstract String G();

    public abstract String H();

    public abstract String I();

    public abstract String J();

    public abstract String K();

    public abstract String L();

    public abstract String M();

    public abstract String N();

    public abstract String O();

    public abstract String P();

    public abstract String Q();

    public abstract String R();

    public abstract String S();

    public abstract String T();

    public abstract String U();

    public abstract String V();

    public abstract String W();

    public abstract String X();

    public abstract Function Y();

    public abstract boolean Z();

    public abstract int a();

    public abstract boolean aa();

    public abstract boolean ab();

    public abstract boolean ac();

    public abstract boolean ad();

    public abstract boolean ae();

    public abstract boolean af();

    public abstract boolean ag();

    public abstract boolean ah();

    public abstract boolean ai();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String al(String str) {
        return (String) Y().apply(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean am() {
        Uri uriQ = ai() ? q() : r();
        return (uriQ == null || Uri.EMPTY.equals(uriQ)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean an() {
        return !TextUtils.isEmpty(N()) && TextUtils.isEmpty(L()) && TextUtils.isEmpty(M());
    }

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract long l();

    public abstract long m();

    public abstract long n();

    public abstract long o();

    public abstract long p();

    public abstract Uri q();

    public abstract Uri r();

    public abstract akbj s();

    public abstract akbl t();

    public abstract aonp u();

    public abstract aukf v();

    public abstract ConversationIdType w();

    public abstract MessageIdType x();

    public abstract bvdk y();

    public abstract cgrc z();
}
