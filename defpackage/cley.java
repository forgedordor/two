package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.telephony.SmsMessage;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarArrays;
import j$.util.DesugarTimeZone;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cley {
    public static final cqce a = cqce.g("Bugle", "SmsDeliverProcessor");
    public final eosc b;
    private final cogw c;
    private final Optional d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final dzuc j;
    private final ajga k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cley(cogw cogwVar, Optional optional, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, eosc eoscVar, fcsu fcsuVar4, fcsu fcsuVar5, dzuc dzucVar, ajga ajgaVar, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13) {
        this.c = cogwVar;
        this.d = optional;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.b = eoscVar;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.j = dzucVar;
        this.k = ajgaVar;
        this.l = fcsuVar6;
        this.m = fcsuVar7;
        this.n = fcsuVar8;
        this.o = fcsuVar9;
        this.p = fcsuVar10;
        this.q = fcsuVar11;
        this.r = fcsuVar12;
        this.s = fcsuVar13;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String b(String str) {
        return str == null ? "" : str.replace('\f', '\n');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean c() {
        return ((aptb) this.p.b()).a() && ((Boolean) this.s.b()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v2, resolved type: char */
    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: char */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: char */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final cldb cldbVar, final Context context, final int i, int i2, SmsMessage[] smsMessageArr, final long j, fhaz fhazVar) throws Throwable {
        String strB;
        int i3;
        long j2;
        cldb cldbVar2;
        cley cleyVar;
        eiju eijuVarI;
        int length = smsMessageArr.length;
        ejwl.a(length > 0);
        SmsMessage smsMessage = smsMessageArr[0];
        final ContentValues contentValues = new ContentValues();
        contentValues.put("address", ((cmvy) this.e.b()).e(smsMessage.getDisplayOriginatingAddress()));
        if (length == 1) {
            strB = b(smsMessageArr[0].getDisplayMessageBody());
        } else {
            StringBuilder sb = new StringBuilder();
            for (SmsMessage smsMessage2 : smsMessageArr) {
                try {
                    sb.append(smsMessage2.getDisplayMessageBody());
                } catch (NullPointerException unused) {
                }
            }
            strB = b(sb.toString());
        }
        contentValues.put("body", strB);
        if (((cmqj) this.f.b()).O()) {
            contentValues.put("date_sent", Long.valueOf(smsMessage.getTimestampMillis()));
        }
        contentValues.put("protocol", Integer.valueOf(smsMessage.getProtocolIdentifier()));
        if (!smsMessage.getPseudoSubject().isEmpty()) {
            contentValues.put("subject", smsMessage.getPseudoSubject());
        }
        contentValues.put("reply_path_present", Integer.valueOf(smsMessage.isReplyPathPresent() ? 1 : 0));
        contentValues.put("service_center", smsMessage.getServiceCenterAddress());
        contentValues.put("error_code", Integer.valueOf(i2));
        if (smsMessage.getMessageClass() == null) {
            i3 = 1;
        } else {
            int i4 = clex.a[smsMessage.getMessageClass().ordinal()];
            if (i4 != 1) {
                i3 = 3;
                if (i4 != 2) {
                    if (i4 == 3) {
                        i3 = 4;
                    } else if (i4 == 4) {
                        i3 = 5;
                    }
                }
            } else {
                i3 = 2;
            }
        }
        contentValues.put("m_cls", Integer.valueOf(i3 - 1));
        cqce cqceVar = a;
        cqceVar.m("deliverSmsMessages");
        long epochMilli = this.c.f().toEpochMilli();
        SmsMessage smsMessage3 = smsMessageArr[0];
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2011, 8, 18);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(epochMilli);
        if (gregorianCalendar2.before(gregorianCalendar)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            String str = simpleDateFormat.format(Long.valueOf(epochMilli));
            long timestampMillis = smsMessage3.getTimestampMillis();
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
            gregorianCalendar3.setTimeInMillis(timestampMillis);
            String str2 = simpleDateFormat.format(gregorianCalendar3.getTime());
            cqbd cqbdVarE = cqceVar.e();
            cqbdVarE.I("Current time is before 2011; use SMS sent time as received time instead.");
            cqbdVarE.A("current time", str);
            cqbdVarE.A("sent time", str2);
            cqbdVarE.r();
            j2 = timestampMillis;
        } else {
            j2 = epochMilli;
        }
        contentValues.put("date", Long.valueOf(j2));
        contentValues.put("read", (Integer) 0);
        contentValues.put("seen", (Integer) 0);
        contentValues.put("sub_id", Integer.valueOf(i));
        final axls axlsVar = new axls(ejwk.b(smsMessage3.getOriginatingAddress()), smsMessage3.getDisplayOriginatingAddress(), smsMessage3.isEmail());
        char c = smsMessage3.getMessageClass() == SmsMessage.MessageClass.CLASS_0 || ((cqjy) this.i.b()).g;
        if (!(c() && ((aprt) this.r.b()).a()) && c == true) {
            this.d.ifPresent(new Consumer() { // from class: clet
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    ((aijh) ((fcsu) obj).b()).u(context, contentValues);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            MessageCoreData messageCoreDataI = ((bveg) this.m.b()).i(null, barn.a, "WapPushSI", ((bbdl) this.n.b()).f(i).f(), contentValues.getAsString("body"), null, j2, j2, true, false, j);
            ajhd ajhdVar = (ajhd) this.l.b();
            elof elofVar = (elof) elpg.b.createBuilder();
            elofVar.copyOnWrite();
            elpg elpgVar = (elpg) elofVar.instance;
            elpgVar.i = 2;
            elpgVar.c |= 2;
            elofVar.copyOnWrite();
            elpg elpgVar2 = (elpg) elofVar.instance;
            elpgVar2.at = 1;
            elpgVar2.e |= 2048;
            elofVar.copyOnWrite();
            elpg elpgVar3 = (elpg) elofVar.instance;
            elpgVar3.h = 1;
            elpgVar3.c = 1 | elpgVar3.c;
            boolean zCM = messageCoreDataI.cM();
            elofVar.copyOnWrite();
            elpg elpgVar4 = (elpg) elofVar.instance;
            elpgVar4.d |= 1073741824;
            elpgVar4.ag = zCM;
            ajhdVar.H(messageCoreDataI, i, elofVar);
            return;
        }
        if (smsMessage3.isReplace()) {
            ((ayqg) this.h.b()).a(smsMessage3.getOriginatingAddress(), contentValues, j).q(cldbVar);
            return;
        }
        dzuc dzucVar = this.j;
        fcsu fcsuVar = this.o;
        dzub dzubVarD = dzucVar.d();
        if ((((apta) fcsuVar.b()).a() && ((Boolean) this.s.b()).booleanValue()) || c()) {
            cldbVar2 = cldbVar;
            cleyVar = this;
            chjc chjcVar = (chjc) cleyVar.q.b();
            Stream streamFilter = DesugarArrays.stream(smsMessageArr).filter(new Predicate() { // from class: clew
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Objects.nonNull((SmsMessage) obj);
                }
            });
            int i5 = ekgb.d;
            List list = (List) streamFilter.collect(ekcv.a);
            fhazVar.getClass();
            list.getClass();
            eijuVarI = auvw.i(chjcVar.a, new chjb(chjcVar, i, j, fhazVar, list, null));
        } else {
            final aydh aydhVar = (aydh) this.g.b();
            eieu eieuVarK = eiiy.k("SmsDeliverProcessordeliver#receiveSms");
            try {
                Optional.empty();
                cldbVar2 = cldbVar;
                cleyVar = this;
                try {
                    eijuVarI = eijx.e(new axlz(Optional.empty())).i(new eooz() { // from class: cles
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            final aydg aydgVar = (aydg) obj;
                            aydgVar.i();
                            Optional.empty();
                            eieu eieuVarK2 = eiiy.k("SmsDeliverProcessor#deliverReceiveSms#transform");
                            final aydh aydhVar2 = aydhVar;
                            final cldb cldbVar3 = cldbVar;
                            long j3 = j;
                            axza axzaVar = axlsVar;
                            int i6 = i;
                            ContentValues contentValues2 = contentValues;
                            cley cleyVar2 = this.a;
                            try {
                                aydgVar.i();
                                eiju eijuVarG = aydhVar2.g(i6, contentValues2, bvdz.VERIFICATION_NA, j3, axzaVar);
                                ejvr ejvrVar = new ejvr() { // from class: cleq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return aydhVar2.b((aydc) obj2);
                                    }
                                };
                                eosc eoscVar = cleyVar2.b;
                                eiju eijuVarH = eijuVarG.h(ejvrVar, eoscVar).h(new ejvr() { // from class: cler
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        aydd ayddVar = (aydd) obj2;
                                        if (ayddVar == null) {
                                            return null;
                                        }
                                        cldb cldbVar4 = cldbVar3;
                                        aydh aydhVar3 = aydhVar2;
                                        aydgVar.i();
                                        aydhVar3.i(aydhVar3.c(ayddVar, cldbVar4));
                                        return null;
                                    }
                                }, eoscVar);
                                eieuVarK2.b(eijuVarH);
                                eieuVarK2.close();
                                return eijuVarH;
                            } finally {
                            }
                        }
                    }, cleyVar.b);
                    eieuVarK.b(eijuVarI);
                    eieuVarK.close();
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        eieuVarK.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        eiju eijuVarA = cleyVar.k.a(dzubVarD, eijuVarI, new dzfh("SmsDeliverProcessor#receiveSms"));
        eijuVarA.k(auwc.a(new cqob(new Consumer() { // from class: cleu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cqce cqceVar2 = cley.a;
                cqceVar2.p("SMS received successfully");
                cqceVar2.l("SMS receiving END");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, new Consumer() { // from class: clev
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cqce cqceVar2 = cley.a;
                cqceVar2.s("Failed to receive SMS", (Throwable) obj);
                cqceVar2.l("SMS receiving END");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        })), eoqg.a);
        if (cldbVar2 != null) {
            cldbVar2.q("ReceiveSms", eijuVarA);
        }
    }
}
