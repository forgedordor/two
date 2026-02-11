package defpackage;

import android.text.TextUtils;
import com.android.vcard.VCardBuilder;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dhgf extends Thread implements ebkz {
    public static final /* synthetic */ int e = 0;
    protected final dgwa d;
    private final fcsu g;
    private ekgb h;
    private Optional i;
    private String j;
    private final BlockingQueue k;
    private final dhjt l;
    private final Object m;
    private final dfcg n;
    private final fcsu o;
    private volatile int p;
    static final dfny a = dfnv.b("accept_messages_to_self_number");
    static final dfny b = dfnv.b("validate_called_party_number");
    static final dfny c = dfnv.b("log_recipient_verify_method");
    private static final dhip f = new dhip("ImsServiceDispatcher");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhgf(dgwa dgwaVar, fcsu fcsuVar, dhjt dhjtVar, dfcg dfcgVar, final epht ephtVar) {
        super("SipDispatcher");
        int i = ekgb.d;
        this.h = ekoe.a;
        this.i = Optional.empty();
        this.k = new LinkedBlockingQueue();
        this.m = new Object();
        this.p = 1;
        this.d = dgwaVar;
        this.g = fcsuVar;
        this.l = dhjtVar;
        this.n = dfcgVar;
        fcsu fcsuVar2 = new fcsu() { // from class: dhgd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                return ephtVar.a();
            }
        };
        this.o = fcsuVar2;
        fcsuVar2.b();
        dhja.d(f, "SIP dispatcher is instantiated", new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional c(ebqr ebqrVar) {
        String strJ = ebqrVar.j("P-Called-Party-ID");
        if (strJ == null) {
            return Optional.empty();
        }
        try {
            ebkr ebkrVar = dhjv.a;
            return Optional.of(ebkr.b(strJ).b.c());
        } catch (ebml unused) {
            return Optional.empty();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String j(ebqr ebqrVar) {
        ebos ebosVar = ebqrVar.y().f;
        if (ebosVar != null) {
            ebma ebmaVar = ebosVar.a.b;
            if (ebmaVar.l()) {
                return (String) Optional.ofNullable(((eblx) ebmaVar).a.b()).orElse("");
            }
            if (ebmaVar instanceof ebly) {
                return ((ebly) ebmaVar).b();
            }
        }
        return "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r7v4, types: [ephj, java.lang.Object] */
    private final boolean k(String str, String str2, String str3) {
        if (TextUtils.equals(str, str2)) {
            dhja.d(f, "matches with username in configuration.", new Object[0]);
            return true;
        }
        if (((Boolean) a.a()).booleanValue() && TextUtils.equals(str, str3)) {
            dhja.d(f, "matches with self number.", new Object[0]);
            return true;
        }
        try {
            String str4 = "+" + String.valueOf(this.o.b().n(str2, null).a());
            if (!str.startsWith(str4)) {
                return false;
            }
            String strSubstring = str2.substring(str4.length());
            String strSubstring2 = str.substring(str4.length());
            return strSubstring.length() > strSubstring2.length() ? strSubstring.endsWith(strSubstring2) : strSubstring2.endsWith(strSubstring);
        } catch (ephe e2) {
            dhja.j(e2, f, "%s", e2.getMessage());
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean l(ebqr ebqrVar) {
        if (!j(ebqrVar).startsWith("anonymous")) {
            return false;
        }
        dgwa dgwaVar = this.d;
        if (dgwaVar.d(ebqrVar.d()).isPresent()) {
            return true;
        }
        return dgwaVar.c(ebqrVar.d()).isPresent();
    }

    protected abstract void a(ebqr ebqrVar);

    protected abstract void b(ebqr ebqrVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebkz
    public final void d() {
        if (isAlive()) {
            return;
        }
        start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebkz
    public final void e(List list, String str) {
        this.h = ekgb.n(list);
        this.i = Collection.EL.stream(list).map(new Function() { // from class: dhfx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str2 = (String) obj;
                int i = dhgf.e;
                try {
                    ebkr ebkrVar = dhjv.a;
                    return ebkr.b(str2).b;
                } catch (ebml unused) {
                    return null;
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: dhfy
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
                return Objects.nonNull((ebma) obj);
            }
        }).map(new Function() { // from class: dhfz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ebma ebmaVar = (ebma) obj;
                ebkr ebkrVar = dhjv.a;
                if (ebmaVar instanceof eblx) {
                    return ((eblx) ebmaVar).e();
                }
                if (ebmaVar instanceof ebly) {
                    return ((ebly) ebmaVar).b();
                }
                return null;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: dhga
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
                String str2 = (String) obj;
                int i = dhgf.e;
                return str2 != null && str2.startsWith("+");
            }
        }).findFirst();
        this.j = str;
        dhja.d(f, "selfNumber:%s", dhiz.PHONE_NUMBER.c(this.i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebkz
    public final void f(ebqr ebqrVar) {
        synchronized (this.m) {
            if (!isAlive()) {
                dhja.r(f, "ImsServiceDispatcher is not running, ignore the sip request", new Object[0]);
                return;
            }
            try {
                this.k.put(ebqrVar);
                this.p = 3;
            } catch (InterruptedException e2) {
                dhja.j(e2, f, "error buffering SIP request: %s", e2.getMessage());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebkz
    public final void g(ebqs ebqsVar) {
        synchronized (this.m) {
            if (!isAlive()) {
                dhja.r(f, "ImsServiceDispatcher is not running, ignore the sip response", new Object[0]);
                return;
            }
            try {
                this.k.put(ebqsVar);
                this.p = 3;
            } catch (InterruptedException e2) {
                dhja.j(e2, f, "error buffering SIP response: %s", e2.getMessage());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void h(ebqr ebqrVar) {
        try {
            ((eblg) this.g).a.s(this.l.n(ebqrVar));
        } catch (ebmn e2) {
            dhja.j(e2, f, "sendFinalResponse failed to send %d response", Integer.valueOf(BasePaymentResult.ERROR_REQUEST_FAILED));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(ebqr ebqrVar, int i, int i2) {
        try {
            ((eblg) this.g).a.s(this.l.o(ebqrVar, i, i2));
        } catch (ebmn e2) {
            dhja.j(e2, f, "sendFinalFailureRespons failed to send %d response", Integer.valueOf(i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0339 A[Catch: Exception -> 0x05a5, TryCatch #12 {Exception -> 0x05a5, blocks: (B:27:0x007d, B:29:0x0092, B:30:0x009a, B:32:0x00ae, B:35:0x00bd, B:37:0x00ce, B:39:0x00df, B:41:0x00f9, B:43:0x00ff, B:70:0x01f6, B:72:0x0202, B:74:0x020a, B:76:0x0216, B:78:0x021e, B:80:0x023f, B:82:0x0245, B:99:0x02b0, B:98:0x02a1, B:176:0x04f8, B:186:0x0526, B:188:0x0532, B:189:0x0537, B:191:0x0543, B:193:0x0549, B:195:0x0551, B:196:0x0556, B:197:0x0565, B:199:0x0571, B:179:0x0503, B:181:0x0509, B:183:0x0511, B:185:0x0519, B:79:0x0223, B:100:0x02c5, B:102:0x02d5, B:103:0x02fe, B:105:0x0304, B:107:0x0316, B:108:0x031b, B:109:0x0330, B:110:0x0339, B:112:0x0349, B:114:0x035b, B:115:0x0364, B:117:0x0370, B:118:0x038b, B:120:0x0397, B:122:0x03a6, B:123:0x03af, B:128:0x03d9, B:129:0x03dd, B:135:0x03e6, B:127:0x03ca, B:136:0x03e7, B:138:0x03f3, B:142:0x040b, B:146:0x0419, B:149:0x0424, B:151:0x042c, B:152:0x0431, B:154:0x0441, B:156:0x0449, B:157:0x044e, B:159:0x045c, B:161:0x0460, B:162:0x0474, B:163:0x04a4, B:165:0x04aa, B:169:0x04b5, B:170:0x04bf, B:171:0x04c8, B:172:0x04d0, B:173:0x04d7, B:175:0x04e3, B:44:0x011e, B:46:0x0124, B:48:0x0141, B:50:0x014a, B:51:0x0151, B:53:0x0162, B:55:0x016b, B:57:0x0173, B:59:0x017f, B:61:0x019d, B:63:0x01a6, B:64:0x01ac, B:66:0x01b2, B:68:0x01bb, B:69:0x01c2, B:130:0x03de, B:131:0x03e1, B:124:0x03b5, B:166:0x04b0, B:84:0x0257, B:85:0x026c, B:87:0x0272, B:88:0x027c, B:90:0x0284, B:92:0x028c, B:93:0x0290, B:95:0x0296), top: B:265:0x007d, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04f8 A[Catch: Exception -> 0x05a5, TryCatch #12 {Exception -> 0x05a5, blocks: (B:27:0x007d, B:29:0x0092, B:30:0x009a, B:32:0x00ae, B:35:0x00bd, B:37:0x00ce, B:39:0x00df, B:41:0x00f9, B:43:0x00ff, B:70:0x01f6, B:72:0x0202, B:74:0x020a, B:76:0x0216, B:78:0x021e, B:80:0x023f, B:82:0x0245, B:99:0x02b0, B:98:0x02a1, B:176:0x04f8, B:186:0x0526, B:188:0x0532, B:189:0x0537, B:191:0x0543, B:193:0x0549, B:195:0x0551, B:196:0x0556, B:197:0x0565, B:199:0x0571, B:179:0x0503, B:181:0x0509, B:183:0x0511, B:185:0x0519, B:79:0x0223, B:100:0x02c5, B:102:0x02d5, B:103:0x02fe, B:105:0x0304, B:107:0x0316, B:108:0x031b, B:109:0x0330, B:110:0x0339, B:112:0x0349, B:114:0x035b, B:115:0x0364, B:117:0x0370, B:118:0x038b, B:120:0x0397, B:122:0x03a6, B:123:0x03af, B:128:0x03d9, B:129:0x03dd, B:135:0x03e6, B:127:0x03ca, B:136:0x03e7, B:138:0x03f3, B:142:0x040b, B:146:0x0419, B:149:0x0424, B:151:0x042c, B:152:0x0431, B:154:0x0441, B:156:0x0449, B:157:0x044e, B:159:0x045c, B:161:0x0460, B:162:0x0474, B:163:0x04a4, B:165:0x04aa, B:169:0x04b5, B:170:0x04bf, B:171:0x04c8, B:172:0x04d0, B:173:0x04d7, B:175:0x04e3, B:44:0x011e, B:46:0x0124, B:48:0x0141, B:50:0x014a, B:51:0x0151, B:53:0x0162, B:55:0x016b, B:57:0x0173, B:59:0x017f, B:61:0x019d, B:63:0x01a6, B:64:0x01ac, B:66:0x01b2, B:68:0x01bb, B:69:0x01c2, B:130:0x03de, B:131:0x03e1, B:124:0x03b5, B:166:0x04b0, B:84:0x0257, B:85:0x026c, B:87:0x0272, B:88:0x027c, B:90:0x0284, B:92:0x028c, B:93:0x0290, B:95:0x0296), top: B:265:0x007d, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0532 A[Catch: Exception -> 0x05a5, TryCatch #12 {Exception -> 0x05a5, blocks: (B:27:0x007d, B:29:0x0092, B:30:0x009a, B:32:0x00ae, B:35:0x00bd, B:37:0x00ce, B:39:0x00df, B:41:0x00f9, B:43:0x00ff, B:70:0x01f6, B:72:0x0202, B:74:0x020a, B:76:0x0216, B:78:0x021e, B:80:0x023f, B:82:0x0245, B:99:0x02b0, B:98:0x02a1, B:176:0x04f8, B:186:0x0526, B:188:0x0532, B:189:0x0537, B:191:0x0543, B:193:0x0549, B:195:0x0551, B:196:0x0556, B:197:0x0565, B:199:0x0571, B:179:0x0503, B:181:0x0509, B:183:0x0511, B:185:0x0519, B:79:0x0223, B:100:0x02c5, B:102:0x02d5, B:103:0x02fe, B:105:0x0304, B:107:0x0316, B:108:0x031b, B:109:0x0330, B:110:0x0339, B:112:0x0349, B:114:0x035b, B:115:0x0364, B:117:0x0370, B:118:0x038b, B:120:0x0397, B:122:0x03a6, B:123:0x03af, B:128:0x03d9, B:129:0x03dd, B:135:0x03e6, B:127:0x03ca, B:136:0x03e7, B:138:0x03f3, B:142:0x040b, B:146:0x0419, B:149:0x0424, B:151:0x042c, B:152:0x0431, B:154:0x0441, B:156:0x0449, B:157:0x044e, B:159:0x045c, B:161:0x0460, B:162:0x0474, B:163:0x04a4, B:165:0x04aa, B:169:0x04b5, B:170:0x04bf, B:171:0x04c8, B:172:0x04d0, B:173:0x04d7, B:175:0x04e3, B:44:0x011e, B:46:0x0124, B:48:0x0141, B:50:0x014a, B:51:0x0151, B:53:0x0162, B:55:0x016b, B:57:0x0173, B:59:0x017f, B:61:0x019d, B:63:0x01a6, B:64:0x01ac, B:66:0x01b2, B:68:0x01bb, B:69:0x01c2, B:130:0x03de, B:131:0x03e1, B:124:0x03b5, B:166:0x04b0, B:84:0x0257, B:85:0x026c, B:87:0x0272, B:88:0x027c, B:90:0x0284, B:92:0x028c, B:93:0x0290, B:95:0x0296), top: B:265:0x007d, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0537 A[Catch: Exception -> 0x05a5, TryCatch #12 {Exception -> 0x05a5, blocks: (B:27:0x007d, B:29:0x0092, B:30:0x009a, B:32:0x00ae, B:35:0x00bd, B:37:0x00ce, B:39:0x00df, B:41:0x00f9, B:43:0x00ff, B:70:0x01f6, B:72:0x0202, B:74:0x020a, B:76:0x0216, B:78:0x021e, B:80:0x023f, B:82:0x0245, B:99:0x02b0, B:98:0x02a1, B:176:0x04f8, B:186:0x0526, B:188:0x0532, B:189:0x0537, B:191:0x0543, B:193:0x0549, B:195:0x0551, B:196:0x0556, B:197:0x0565, B:199:0x0571, B:179:0x0503, B:181:0x0509, B:183:0x0511, B:185:0x0519, B:79:0x0223, B:100:0x02c5, B:102:0x02d5, B:103:0x02fe, B:105:0x0304, B:107:0x0316, B:108:0x031b, B:109:0x0330, B:110:0x0339, B:112:0x0349, B:114:0x035b, B:115:0x0364, B:117:0x0370, B:118:0x038b, B:120:0x0397, B:122:0x03a6, B:123:0x03af, B:128:0x03d9, B:129:0x03dd, B:135:0x03e6, B:127:0x03ca, B:136:0x03e7, B:138:0x03f3, B:142:0x040b, B:146:0x0419, B:149:0x0424, B:151:0x042c, B:152:0x0431, B:154:0x0441, B:156:0x0449, B:157:0x044e, B:159:0x045c, B:161:0x0460, B:162:0x0474, B:163:0x04a4, B:165:0x04aa, B:169:0x04b5, B:170:0x04bf, B:171:0x04c8, B:172:0x04d0, B:173:0x04d7, B:175:0x04e3, B:44:0x011e, B:46:0x0124, B:48:0x0141, B:50:0x014a, B:51:0x0151, B:53:0x0162, B:55:0x016b, B:57:0x0173, B:59:0x017f, B:61:0x019d, B:63:0x01a6, B:64:0x01ac, B:66:0x01b2, B:68:0x01bb, B:69:0x01c2, B:130:0x03de, B:131:0x03e1, B:124:0x03b5, B:166:0x04b0, B:84:0x0257, B:85:0x026c, B:87:0x0272, B:88:0x027c, B:90:0x0284, B:92:0x028c, B:93:0x0290, B:95:0x0296), top: B:265:0x007d, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017f A[Catch: Exception -> 0x05a5, PHI: r2
      0x017f: PHI (r2v10 boolean) = (r2v9 boolean), (r2v16 boolean) binds: [B:52:0x0160, B:58:0x017d] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {Exception -> 0x05a5, blocks: (B:27:0x007d, B:29:0x0092, B:30:0x009a, B:32:0x00ae, B:35:0x00bd, B:37:0x00ce, B:39:0x00df, B:41:0x00f9, B:43:0x00ff, B:70:0x01f6, B:72:0x0202, B:74:0x020a, B:76:0x0216, B:78:0x021e, B:80:0x023f, B:82:0x0245, B:99:0x02b0, B:98:0x02a1, B:176:0x04f8, B:186:0x0526, B:188:0x0532, B:189:0x0537, B:191:0x0543, B:193:0x0549, B:195:0x0551, B:196:0x0556, B:197:0x0565, B:199:0x0571, B:179:0x0503, B:181:0x0509, B:183:0x0511, B:185:0x0519, B:79:0x0223, B:100:0x02c5, B:102:0x02d5, B:103:0x02fe, B:105:0x0304, B:107:0x0316, B:108:0x031b, B:109:0x0330, B:110:0x0339, B:112:0x0349, B:114:0x035b, B:115:0x0364, B:117:0x0370, B:118:0x038b, B:120:0x0397, B:122:0x03a6, B:123:0x03af, B:128:0x03d9, B:129:0x03dd, B:135:0x03e6, B:127:0x03ca, B:136:0x03e7, B:138:0x03f3, B:142:0x040b, B:146:0x0419, B:149:0x0424, B:151:0x042c, B:152:0x0431, B:154:0x0441, B:156:0x0449, B:157:0x044e, B:159:0x045c, B:161:0x0460, B:162:0x0474, B:163:0x04a4, B:165:0x04aa, B:169:0x04b5, B:170:0x04bf, B:171:0x04c8, B:172:0x04d0, B:173:0x04d7, B:175:0x04e3, B:44:0x011e, B:46:0x0124, B:48:0x0141, B:50:0x014a, B:51:0x0151, B:53:0x0162, B:55:0x016b, B:57:0x0173, B:59:0x017f, B:61:0x019d, B:63:0x01a6, B:64:0x01ac, B:66:0x01b2, B:68:0x01bb, B:69:0x01c2, B:130:0x03de, B:131:0x03e1, B:124:0x03b5, B:166:0x04b0, B:84:0x0257, B:85:0x026c, B:87:0x0272, B:88:0x027c, B:90:0x0284, B:92:0x028c, B:93:0x0290, B:95:0x0296), top: B:265:0x007d, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f6 A[Catch: Exception -> 0x05a5, TryCatch #12 {Exception -> 0x05a5, blocks: (B:27:0x007d, B:29:0x0092, B:30:0x009a, B:32:0x00ae, B:35:0x00bd, B:37:0x00ce, B:39:0x00df, B:41:0x00f9, B:43:0x00ff, B:70:0x01f6, B:72:0x0202, B:74:0x020a, B:76:0x0216, B:78:0x021e, B:80:0x023f, B:82:0x0245, B:99:0x02b0, B:98:0x02a1, B:176:0x04f8, B:186:0x0526, B:188:0x0532, B:189:0x0537, B:191:0x0543, B:193:0x0549, B:195:0x0551, B:196:0x0556, B:197:0x0565, B:199:0x0571, B:179:0x0503, B:181:0x0509, B:183:0x0511, B:185:0x0519, B:79:0x0223, B:100:0x02c5, B:102:0x02d5, B:103:0x02fe, B:105:0x0304, B:107:0x0316, B:108:0x031b, B:109:0x0330, B:110:0x0339, B:112:0x0349, B:114:0x035b, B:115:0x0364, B:117:0x0370, B:118:0x038b, B:120:0x0397, B:122:0x03a6, B:123:0x03af, B:128:0x03d9, B:129:0x03dd, B:135:0x03e6, B:127:0x03ca, B:136:0x03e7, B:138:0x03f3, B:142:0x040b, B:146:0x0419, B:149:0x0424, B:151:0x042c, B:152:0x0431, B:154:0x0441, B:156:0x0449, B:157:0x044e, B:159:0x045c, B:161:0x0460, B:162:0x0474, B:163:0x04a4, B:165:0x04aa, B:169:0x04b5, B:170:0x04bf, B:171:0x04c8, B:172:0x04d0, B:173:0x04d7, B:175:0x04e3, B:44:0x011e, B:46:0x0124, B:48:0x0141, B:50:0x014a, B:51:0x0151, B:53:0x0162, B:55:0x016b, B:57:0x0173, B:59:0x017f, B:61:0x019d, B:63:0x01a6, B:64:0x01ac, B:66:0x01b2, B:68:0x01bb, B:69:0x01c2, B:130:0x03de, B:131:0x03e1, B:124:0x03b5, B:166:0x04b0, B:84:0x0257, B:85:0x026c, B:87:0x0272, B:88:0x027c, B:90:0x0284, B:92:0x028c, B:93:0x0290, B:95:0x0296), top: B:265:0x007d, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202 A[Catch: Exception -> 0x05a5, TryCatch #12 {Exception -> 0x05a5, blocks: (B:27:0x007d, B:29:0x0092, B:30:0x009a, B:32:0x00ae, B:35:0x00bd, B:37:0x00ce, B:39:0x00df, B:41:0x00f9, B:43:0x00ff, B:70:0x01f6, B:72:0x0202, B:74:0x020a, B:76:0x0216, B:78:0x021e, B:80:0x023f, B:82:0x0245, B:99:0x02b0, B:98:0x02a1, B:176:0x04f8, B:186:0x0526, B:188:0x0532, B:189:0x0537, B:191:0x0543, B:193:0x0549, B:195:0x0551, B:196:0x0556, B:197:0x0565, B:199:0x0571, B:179:0x0503, B:181:0x0509, B:183:0x0511, B:185:0x0519, B:79:0x0223, B:100:0x02c5, B:102:0x02d5, B:103:0x02fe, B:105:0x0304, B:107:0x0316, B:108:0x031b, B:109:0x0330, B:110:0x0339, B:112:0x0349, B:114:0x035b, B:115:0x0364, B:117:0x0370, B:118:0x038b, B:120:0x0397, B:122:0x03a6, B:123:0x03af, B:128:0x03d9, B:129:0x03dd, B:135:0x03e6, B:127:0x03ca, B:136:0x03e7, B:138:0x03f3, B:142:0x040b, B:146:0x0419, B:149:0x0424, B:151:0x042c, B:152:0x0431, B:154:0x0441, B:156:0x0449, B:157:0x044e, B:159:0x045c, B:161:0x0460, B:162:0x0474, B:163:0x04a4, B:165:0x04aa, B:169:0x04b5, B:170:0x04bf, B:171:0x04c8, B:172:0x04d0, B:173:0x04d7, B:175:0x04e3, B:44:0x011e, B:46:0x0124, B:48:0x0141, B:50:0x014a, B:51:0x0151, B:53:0x0162, B:55:0x016b, B:57:0x0173, B:59:0x017f, B:61:0x019d, B:63:0x01a6, B:64:0x01ac, B:66:0x01b2, B:68:0x01bb, B:69:0x01c2, B:130:0x03de, B:131:0x03e1, B:124:0x03b5, B:166:0x04b0, B:84:0x0257, B:85:0x026c, B:87:0x0272, B:88:0x027c, B:90:0x0284, B:92:0x028c, B:93:0x0290, B:95:0x0296), top: B:265:0x007d, inners: #1, #3, #5, #6 }] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r5v5, types: [ebqq] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ebqr ebqrVar;
        dhip dhipVar;
        String strD;
        ebob ebobVarD;
        ebmk ebmkVarD;
        Object objB;
        dhja.d(f, "Start background processing", new Object[0]);
        synchronized (this.m) {
            this.p = 2;
        }
        ?? r0 = null;
        while (true) {
            try {
                ebqrVar = (ebqq) this.k.take();
            } catch (InterruptedException unused) {
                synchronized (this.m) {
                    ebqrVar = r0;
                }
            }
            if (ebqrVar != null) {
                try {
                } catch (Exception e2) {
                    e = e2;
                }
                if (ebqrVar.x()) {
                    ebqs ebqsVar = (ebqs) ebqrVar;
                    if (ebqsVar.y() > 199) {
                        dhja.r(f, "not a provisional response: %s", Integer.valueOf(ebqsVar.y()));
                    } else {
                        Optional optionalC = this.d.c(ebqsVar.d());
                        if (optionalC.isPresent()) {
                            ((dgwe) optionalC.get()).V(ebqsVar);
                        } else {
                            dhja.h(f, "no session to handle the response: %s", Integer.valueOf(ebqsVar.y()));
                        }
                    }
                } else {
                    final ebqr ebqrVar2 = ebqrVar;
                    try {
                        dhipVar = f;
                        dhja.l(dhipVar, "dispatch %s request", ebqrVar2.z());
                        strD = ebqrVar2.d();
                    } catch (Exception e3) {
                        e = e3;
                        try {
                            dhja.j(e, f, "Error while dispatching request: %s", e.getMessage());
                        } catch (Exception e4) {
                            e = e4;
                            dhja.j(e, f, "Unexpected exception dispatching message: %s", dhiz.SIP_MESSAGE.c(ebqrVar));
                            synchronized (this.m) {
                            }
                        }
                        synchronized (this.m) {
                        }
                    }
                    if (strD == null) {
                        dhja.r(dhipVar, "Invalid request missing call-ID", new Object[0]);
                    } else {
                        dfny dfnyVar = b;
                        if (((Boolean) dfnyVar.a()).booleanValue() || ((Boolean) c.a()).booleanValue()) {
                            if (dhjv.z(ebqrVar2)) {
                                boolean zBooleanValue = ((Boolean) c.a()).booleanValue();
                                if (Collection.EL.stream(this.h).anyMatch(new Predicate() { // from class: dhgb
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
                                        int i = dhgf.e;
                                        return dhjv.A((String) obj, ebqrVar2.m());
                                    }
                                })) {
                                    dhja.d(dhipVar, "To header matches with P-Associated-URI.", new Object[0]);
                                    if (zBooleanValue) {
                                        this.n.b(strD, 2);
                                    }
                                } else if (Collection.EL.stream(this.h).anyMatch(new Predicate() { // from class: dhgc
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
                                        return dhjv.A((String) obj, (String) dhgf.c(ebqrVar2).orElse(""));
                                    }
                                })) {
                                    dhja.d(dhipVar, "P-Called-Party-ID header matches with P-Associated-URI.", new Object[0]);
                                    if (zBooleanValue) {
                                        this.n.b(strD, 4);
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    if (!((Boolean) dfnyVar.a()).booleanValue()) {
                                        if (k(j(ebqrVar2), ((eblg) this.g).a.h(), (String) this.i.orElse(""))) {
                                            dhja.d(dhipVar, "Target number matches.", new Object[0]);
                                            if (zBooleanValue) {
                                                this.n.b(strD, 3);
                                            }
                                        } else if (l(ebqrVar2)) {
                                            dhja.d(dhipVar, "AnonymousRequest.", new Object[0]);
                                            if (zBooleanValue) {
                                                this.n.b(strD, 5);
                                            }
                                        } else {
                                            dhiz dhizVar = dhiz.URI;
                                            dhja.r(dhipVar, "Not acceptable message addressed to ToHeader: %s, P-Called-Party: %s", dhizVar.c(ebqrVar2.m()), dhizVar.c(c(ebqrVar2)));
                                            dhja.r(dhipVar, "Invalid destination.", new Object[0]);
                                            i(ebqrVar2, 488, 14);
                                            this.n.a(strD, strD, 2, 63, false);
                                        }
                                    }
                                }
                                if ("NOTIFY".equals(ebqrVar2.z())) {
                                    Optional optionalC2 = this.d.c(ebqrVar2.d());
                                    if (optionalC2.isPresent()) {
                                        dgwe dgweVar = (dgwe) optionalC2.get();
                                        if (ebqrVar2.z().equals("UPDATE")) {
                                            dgweVar.v.a(dgweVar.l, ebqrVar2);
                                        } else if (ebqrVar2.z().equals("BYE")) {
                                            dhja.l(dgwe.f, "Receive a BYE message from the remote", new Object[0]);
                                            ebqrVar2.y();
                                            dgweVar.at();
                                            dgweVar.t = ebqrVar2;
                                            dgweVar.Q(ebqrVar2);
                                            dgweVar.n(1, 19);
                                        } else if (ebqrVar2.z().equals("CANCEL")) {
                                            dhip dhipVar2 = dgwe.f;
                                            dhja.l(dhipVar2, "Receive a CANCEL message from the remote", new Object[0]);
                                            ebky ebkyVar = dgweVar.l;
                                            if (ebkyVar.l) {
                                                dhja.l(dhipVar2, "Ignore the received CANCEL message from the remote (session already established)", new Object[0]);
                                            } else {
                                                ebqrVar2.y();
                                                dgweVar.at();
                                                try {
                                                    ebkyVar.b();
                                                    dhja.l(dhipVar2, "Send 200 OK", new Object[0]);
                                                    dgweVar.ad(dgweVar.A.n(ebqrVar2));
                                                } catch (Exception e5) {
                                                    dhja.j(e5, dgwe.f, "Session cancel has failed: %s", e5.getMessage());
                                                }
                                                dgweVar.n = 3;
                                                Object obj = dgweVar.h;
                                                synchronized (obj) {
                                                    obj.notify();
                                                }
                                            }
                                        } else if (ebqrVar2.z().equals("INVITE")) {
                                            ebqrVar2.y();
                                            dgweVar.at();
                                            ebqo ebqoVarC = ebqrVar2.c("application/sdp");
                                            ebky ebkyVar2 = dgweVar.l;
                                            ebqo ebqoVarG = ebkyVar2.g();
                                            if (ebqoVarC == null || ebqoVarG == null) {
                                                dgweVar.as(ebqrVar2, ebkyVar2.d, 3);
                                            } else {
                                                String strB = ebqoVarC.b();
                                                String strB2 = ebqoVarG.b();
                                                if (strB == null || strB2 == null) {
                                                    dgweVar.as(ebqrVar2, ebkyVar2.d, 4);
                                                } else {
                                                    try {
                                                        int iIndexOf = strB.indexOf("o=");
                                                        if (iIndexOf != -1) {
                                                            int iIndexOf2 = strB.indexOf(VCardBuilder.VCARD_END_OF_LINE, iIndexOf);
                                                            if (iIndexOf2 == -1) {
                                                                iIndexOf2 = strB.length() - 1;
                                                            }
                                                            ebkg ebkgVarE = ebkg.e(strB.substring(iIndexOf, iIndexOf2));
                                                            int iIndexOf3 = strB2.indexOf("o=");
                                                            if (iIndexOf3 != -1) {
                                                                int iIndexOf4 = strB2.indexOf(VCardBuilder.VCARD_END_OF_LINE, iIndexOf3);
                                                                if (iIndexOf4 == -1) {
                                                                    iIndexOf4 = strB2.length() - 1;
                                                                }
                                                                if (!ebkgVarE.equals(ebkg.e(strB2.substring(iIndexOf3, iIndexOf4)))) {
                                                                    if (dgweVar.s != null) {
                                                                        dhja.d(dgwe.f, "Session update pending, rejecting", new Object[0]);
                                                                        dgweVar.aq(ebqrVar2, dgweVar.l.d, 9);
                                                                    } else {
                                                                        ebky ebkyVar3 = dgweVar.l;
                                                                        ebkyVar3.p = ebqrVar2;
                                                                        ebkyVar3.t = (ebqo[]) ebqrVar2.o().toArray(new ebqo[ebqrVar2.o().size()]);
                                                                        dgweVar.p = false;
                                                                        dgweVar.n = 0;
                                                                        dgweVar.s = new dgwd(dgweVar);
                                                                        dgweVar.s.start();
                                                                        Iterator it = dgweVar.g.iterator();
                                                                        while (it.hasNext()) {
                                                                            try {
                                                                                ((dgwh) it.next()).n();
                                                                            } catch (Exception e6) {
                                                                                dhja.j(e6, dgwe.f, "handleSessionUpdateReceived: Call to listener failed with error", new Object[0]);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (ebki unused2) {
                                                    }
                                                    dgweVar.v.a(dgweVar.l, ebqrVar2);
                                                }
                                            }
                                        } else if (!ebqrVar2.z().equals("REFER")) {
                                            dhja.d(dhipVar, "Unknown subsequent request %s %s", ebqrVar2.z(), ebqrVar2.d());
                                        }
                                    }
                                } else {
                                    String strJ = ebqrVar2.j("Event");
                                    if (strJ == null || !strJ.trim().equals("refer")) {
                                        dgwa dgwaVar = this.d;
                                        Optional optionalD = dgwaVar.d(ebqrVar2.d());
                                        if (optionalD.isEmpty()) {
                                            final String strD2 = ebqrVar2.d();
                                            optionalD = Collection.EL.stream(dgwaVar.a).map(new Function() { // from class: dgvr
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    dgvq dgvqVar = (dgvq) obj2;
                                                    int i = dgwa.b;
                                                    final String str = strD2;
                                                    dgwm dgwmVar = null;
                                                    if (str != null) {
                                                        dgwv dgwvVar = dgvqVar.e;
                                                        List list = (List) Collection.EL.stream(dgwvVar.a).map(new Function() { // from class: dgwu
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            /* renamed from: andThen */
                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                return Function$CC.$default$andThen(this, function);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj3) {
                                                                return (dgwm) ((dhgn) obj3);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Function compose(Function function) {
                                                                return Function$CC.$default$compose(this, function);
                                                            }
                                                        }).collect(Collectors.toList());
                                                        dgwvVar.a();
                                                        dgwmVar = (dgwm) Collection.EL.stream(list).filter(new Predicate() { // from class: dgvp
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
                                                            public final boolean test(Object obj3) {
                                                                return str.equals(((dgwm) obj3).e.a);
                                                            }
                                                        }).findAny().orElse(null);
                                                    }
                                                    return Optional.ofNullable(dgwmVar);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).filter(new Predicate() { // from class: dgvs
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
                                                public final boolean test(Object obj2) {
                                                    return ((Optional) obj2).isPresent();
                                                }
                                            }).map(new Function() { // from class: dgvt
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    return (dgwm) ((Optional) obj2).get();
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }).findAny();
                                        }
                                        if (optionalD.isPresent()) {
                                            dgwm dgwmVar = (dgwm) optionalD.get();
                                            if (ebqrVar2.z().equals("NOTIFY")) {
                                                dgwmVar.h(ebqrVar2);
                                            } else {
                                                dhja.d(dhipVar, "Unknown subsequent request %s %s", ebqrVar2.z(), ebqrVar2.d());
                                            }
                                        } else {
                                            i(ebqrVar2, 481, 8);
                                            ebobVarD = ebqrVar2.a.d("Accept-Contact");
                                            if (ebobVarD != null && (ebmkVarD = ebobVarD.d()) != null && (objB = ebmkVarD.b("+sip.instance")) != null && !objB.equals(this.j)) {
                                                dhja.r(dhipVar, "Ignoring request which is not for this instance (%s)", this.j);
                                            } else if (!ebqrVar2.z().equals("MESSAGE")) {
                                                b(ebqrVar2);
                                            } else if (ebqrVar2.z().equals("OPTIONS")) {
                                                String strI = ebqrVar2.i();
                                                if (strI == null || !strI.contains("pinger")) {
                                                    ((dgxi) this.d.b(dgxi.class)).q(ebqrVar2);
                                                } else {
                                                    h(ebqrVar2);
                                                }
                                            } else {
                                                if (ebqrVar2.z().equals("INVITE")) {
                                                    try {
                                                        try {
                                                            ((eblg) this.g).a.s(this.l.h(ebqrVar2, null, 100));
                                                        } catch (ebmn unused3) {
                                                            dhja.h(f, "Can't send a 100 Trying response", new Object[0]);
                                                            a(ebqrVar2);
                                                            synchronized (this.m) {
                                                            }
                                                        }
                                                        a(ebqrVar2);
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        dhja.j(e, f, "Error while dispatching request: %s", e.getMessage());
                                                        synchronized (this.m) {
                                                        }
                                                    }
                                                } else if (ebqrVar2.z().equals("BYE")) {
                                                    h(ebqrVar2);
                                                }
                                                synchronized (this.m) {
                                                    if (this.k.size() == 0) {
                                                        this.p = 2;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        dgwa dgwaVar2 = this.d;
                                        final String strD3 = ebqrVar2.d();
                                        Optional optionalEmpty = strD3 == null ? Optional.empty() : Collection.EL.stream(dgwaVar2.a).flatMap(new Function() { // from class: dgvy
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj2) {
                                                CopyOnWriteArrayList copyOnWriteArrayList = ((dgvq) obj2).b;
                                                int i = dgwa.b;
                                                return Collection.EL.stream(copyOnWriteArrayList);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).filter(new Predicate() { // from class: dgvz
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
                                            public final boolean test(Object obj2) {
                                                int i = dgwa.b;
                                                return strD3.equals(((dgvm) obj2).c.a);
                                            }
                                        }).findAny();
                                        if (optionalEmpty.isPresent()) {
                                            dgvm dgvmVar = (dgvm) optionalEmpty.get();
                                            if (ebqrVar2.z().equals("NOTIFY")) {
                                                try {
                                                    ((eblg) dgvmVar.d).a.s(dgvmVar.b.n(ebqrVar2));
                                                    CopyOnWriteArrayList copyOnWriteArrayList = dgvmVar.a;
                                                    Iterator it2 = copyOnWriteArrayList.iterator();
                                                    while (it2.hasNext()) {
                                                        ((dgvo) it2.next()).e();
                                                    }
                                                    String strJ2 = ebqrVar2.j("Subscription-State");
                                                    if (strJ2 != null && strJ2.contains("terminated;")) {
                                                        Iterator it3 = copyOnWriteArrayList.iterator();
                                                        while (it3.hasNext()) {
                                                            ((dgvo) it3.next()).f();
                                                        }
                                                    }
                                                } catch (Exception e8) {
                                                    dhja.i(e8, "Error while processing notify: %s", e8.getMessage());
                                                }
                                            } else {
                                                dhja.d(dhipVar, "Unknown subsequent request %s %s", ebqrVar2.z(), ebqrVar2.d());
                                            }
                                        } else {
                                            ebobVarD = ebqrVar2.a.d("Accept-Contact");
                                            if (ebobVarD != null) {
                                                dhja.r(dhipVar, "Ignoring request which is not for this instance (%s)", this.j);
                                            }
                                            if (!ebqrVar2.z().equals("MESSAGE")) {
                                            }
                                        }
                                    }
                                }
                            } else if ("NOTIFY".equals(ebqrVar2.z())) {
                            }
                        } else if (!Collection.EL.stream(this.h).anyMatch(new Predicate() { // from class: dhge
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
                            public final boolean test(Object obj2) {
                                int i = dhgf.e;
                                return dhjv.A((String) obj2, ebqrVar2.m());
                            }
                        })) {
                            dhja.d(dhipVar, "To header matches with none of associated URIs.", new Object[0]);
                            String strJ3 = j(ebqrVar2);
                            if (dhjv.z(ebqrVar2) && !k(strJ3, ((eblg) this.g).a.h(), (String) this.i.orElse("")) && !l(ebqrVar2)) {
                                dhja.r(dhipVar, "Not acceptable message addressed to %s", dhiz.PHONE_NUMBER.c(strJ3));
                                i(ebqrVar2, 488, 14);
                                this.n.a(strD, strD, 2, 63, false);
                            }
                        }
                    }
                }
                synchronized (this.m) {
                }
            }
            r0 = ebqrVar;
        }
    }
}
