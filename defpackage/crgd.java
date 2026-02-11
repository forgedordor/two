package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.chat.smartmessaging.smartreply.android.LanguageDetectorJni;
import com.google.chat.smartmessaging.smartreply.android.SensitiveClassifierJni;
import com.google.chat.smartmessaging.smartreply.android.models.assistant.IntentClassifierJni;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Future;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crgd implements cray, cqci {
    private final fcsu A;
    private final crau B;
    private final fcsu C;
    private boolean D;
    private boolean E;
    private final fctc F;
    private final fctc G;
    private final fdap H;
    public final fcsu a;
    public final fcsu b;
    public final fcyh c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final cogw h;
    public final crhm i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final cqce n;
    public final ConcurrentMap o;
    public ejkp p;
    public long q;
    public final Locale r;
    public final feav s;
    private final Context t;
    private final fcsu u;
    private final fcsu v;
    private final fcyh w;
    private final eosc x;
    private final fcyh y;
    private final fdjx z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crgd(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcyh fcyhVar, eosc eoscVar, fcyh fcyhVar2, fcyh fcyhVar3, fdjx fdjxVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, crau crauVar, fcsu fcsuVar9, fcsu fcsuVar10, cogw cogwVar, crhm crhmVar, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcyhVar.getClass();
        eoscVar.getClass();
        fcyhVar2.getClass();
        fcyhVar3.getClass();
        fdjxVar.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar8.getClass();
        crauVar.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        cogwVar.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar15.getClass();
        this.t = context;
        this.a = fcsuVar;
        this.u = fcsuVar2;
        this.b = fcsuVar3;
        this.v = fcsuVar4;
        this.w = fcyhVar;
        this.x = eoscVar;
        this.c = fcyhVar2;
        this.y = fcyhVar3;
        this.z = fdjxVar;
        this.d = fcsuVar5;
        this.A = fcsuVar6;
        this.e = fcsuVar7;
        this.f = fcsuVar8;
        this.B = crauVar;
        this.C = fcsuVar9;
        this.g = fcsuVar10;
        this.h = cogwVar;
        this.i = crhmVar;
        this.j = fcsuVar11;
        this.k = fcsuVar12;
        this.l = fcsuVar13;
        this.m = fcsuVar14;
        this.n = cqce.g("Bugle", "SmartSuggestionRequester");
        this.F = fctd.a(new fdae() { // from class: crfl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new crgv((ejly) this.a.d.b());
            }
        });
        this.G = fctd.a(new fdae() { // from class: crfm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new crgw((ejly) this.a.d.b());
            }
        });
        this.H = new elge(new crft(this, null));
        this.o = new ConcurrentHashMap();
        this.r = craf.c(context);
        this.s = new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final emir k(int i, long j) {
        emiq emiqVar = (emiq) emir.a.createBuilder();
        emiqVar.copyOnWrite();
        emir emirVar = (emir) emiqVar.instance;
        emirVar.c = i - 2;
        emirVar.b |= 1;
        emiqVar.copyOnWrite();
        emir emirVar2 = (emir) emiqVar.instance;
        emirVar2.b |= 2;
        emirVar2.d = j;
        evsn evsnVarBuild = emiqVar.build();
        evsnVarBuild.getClass();
        return (emir) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        try {
            this.n.p("Loading Smart Reply JNIs.");
            boolean z = (!this.B.a()) | this.E;
            this.E = z;
            if (!z) {
                crew.c();
                cqdk.b("sensitive_classifier_jni");
                cqdk.b("pumpkin_jni_android");
                this.D = true;
            }
        } catch (UnsatisfiedLinkError e) {
            if (!Thread.currentThread().isInterrupted()) {
                this.D = true;
            }
            cqbd cqbdVarE = this.n.e();
            cqbdVarE.I("Problem linking Smart Reply JNIs.");
            cqbdVarE.s(e);
            this.E = true;
        } catch (Throwable th) {
            if (!Thread.currentThread().isInterrupted()) {
                this.D = true;
            }
            cqbd cqbdVarE2 = this.n.e();
            cqbdVarE2.I("Problem loading Smart Reply JNIs.");
            cqbdVarE2.s(th);
            this.E = true;
        }
        if (this.E) {
            return;
        }
        try {
            cqdk.b("mediapipe_tasks_vision_jni");
        } catch (Throwable th2) {
            cqbd cqbdVarE3 = this.n.e();
            cqbdVarE3.I("Problem loading Mediapipe Text Classifier JNIs.");
            cqbdVarE3.s(th2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean m() {
        return this.p == null && !this.E;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cray
    public final eiju a(List list) throws IOException {
        list.getClass();
        eieu eieuVarH = eiiy.h("SmartSuggestionRequesterImpl#generateSmartSuggestions");
        try {
            eiju eijuVarC = auvw.c(this.z, fcyi.a, fdjz.a, new crfu(this, list, null));
            fczl.a(eieuVarH, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cray
    public final eiju b(List list, final String str) {
        list.getClass();
        str.getClass();
        if (list.isEmpty()) {
            eiju eijuVarE = eijx.e(false);
            eijuVarE.getClass();
            return eijuVarE;
        }
        eiju eijuVarC = auvw.c(this.z, fcyi.a, fdjz.a, new crga(this, list, (MessageCoreData) list.get(0), null));
        Future future = (Future) this.o.put(str, eijuVarC);
        if (future != null) {
            future.cancel(false);
        }
        final fdap fdapVar = new fdap() { // from class: crfj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Boolean bool = (Boolean) obj;
                return bool;
            }
        };
        return eijuVarC.h(new ejvr() { // from class: crfk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }
        }, this.x);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[MOVE, MOVE, MOVE, MOVE, CONST, MOVE] complete}, expected: {[MOVE, MOVE, MOVE, MOVE, CONST] complete} */
    /* JADX DEBUG: Multi-variable search result rejected for r0v196, resolved type: E */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0994 A[Catch: all -> 0x09ab, Exception -> 0x0a15, TRY_ENTER, TryCatch #6 {all -> 0x09ab, blocks: (B:536:0x0994, B:537:0x0997, B:538:0x09aa, B:496:0x0905, B:497:0x0906, B:502:0x0939, B:503:0x0941), top: B:703:0x0906 }] */
    /* JADX WARN: Removed duplicated region for block: B:639:0x0af6  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x0bd6  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x0709 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:706:0x0a6d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:762:0x0a51 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:799:0x084b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0b1e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0939 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0169 A[Catch: Exception -> 0x0bd9, TryCatch #15 {Exception -> 0x0bd9, blocks: (B:88:0x0160, B:90:0x0169, B:91:0x016b, B:98:0x017f, B:109:0x0198, B:110:0x01a1, B:113:0x01a6, B:115:0x01b7, B:123:0x01c8, B:122:0x01c5, B:130:0x0202, B:131:0x0209, B:125:0x01ca, B:127:0x01ed, B:129:0x01f4, B:128:0x01f2, B:132:0x020a, B:76:0x0132, B:78:0x0137, B:80:0x013e, B:83:0x0147, B:85:0x014c, B:86:0x0155, B:79:0x013c, B:87:0x0156), top: B:714:0x0055, inners: #49 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0176  */
    /* JADX WARN: Type inference failed for: r0v20, types: [euof, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ejkp c(ejjv ejjvVar, ekfw ekfwVar) throws Exception {
        boolean z;
        ejji ejjiVar;
        String str;
        Locale locale;
        ejpb ejpbVarA;
        HashMap map;
        ejjt ejjtVar;
        int iA;
        ejpb ejpbVar;
        int i;
        Optional optionalOf;
        Optional optionalEmpty;
        int i2;
        ekph ekphVar;
        int i3;
        ekfw ekfwVar2;
        Optional optional;
        ejol ejolVar;
        Context context;
        Iterator it;
        Context context2;
        String str2;
        ejkt ejktVar;
        Iterator it2;
        crfh crfhVar;
        ejjz ejjzVar;
        ejit ejitVar;
        int i4;
        Object objC;
        ejjz ejjzVar2;
        String str3;
        int i5;
        ejkz ejmtVar;
        long j;
        long jNativeCreate;
        Throwable th;
        sqb sqbVar;
        eyzy eyzyVarB;
        Iterator it3;
        ejjz ejjzVar3;
        String str4;
        String strA;
        int iB;
        ejha ejhaVar;
        InputStream inputStreamF;
        String str5;
        ejjv ejjvVar2 = ejjvVar;
        crfh crfhVar2 = new crfh(this);
        ejly ejlyVar = (ejly) this.d.b();
        ejkt ejktVar2 = (ejkt) this.F.a();
        ejku ejkuVar = (ejku) this.G.a();
        Object objE = crfg.a.e();
        objE.getClass();
        int iIntValue = ((Number) objE).intValue();
        Locale locale2 = this.r;
        ekgb ekgbVarG = ekfwVar.g();
        Context context3 = this.t;
        if (ejlyVar == null) {
            throw new ejkv("Cannot initialize SmartReplyLib with a null fileProvider.");
        }
        if (ejktVar2 == null) {
            throw new ejkv("Cannot initialize SmartReplyLib with a null predictorFactory.");
        }
        boolean z2 = ejjvVar2.h;
        ekph ekphVar2 = new ekph(ezan.SPAM);
        try {
            ejjiVar = ejjvVar2.i;
            if (ejjiVar == null) {
                ejjiVar = ejji.b;
            }
            str = "null";
        } catch (Exception e) {
            e = e;
            z = z2;
        }
        try {
            try {
                if (ejkuVar instanceof ejks) {
                    ejpbVarA = ejkp.a(ejjiVar);
                    locale = locale2;
                    z = z2;
                } else {
                    int i6 = ejjiVar.d;
                    int iA2 = ejiy.a(i6);
                    int i7 = iA2 - 1;
                    if (iA2 == 0) {
                        throw null;
                    }
                    if (i7 != 0) {
                        locale = locale2;
                        if (i7 != 1) {
                            int iA3 = ejiy.a(i6);
                            if (iA3 == 1) {
                                str = "DEFAULT_METHOD_CONFIG";
                            } else if (iA3 == 2) {
                                str = "MODEL_BASED_RERANKER_CONFIG";
                            } else if (iA3 == 3) {
                                str = "METHODCONFIG_NOT_SET";
                            }
                            throw new ejkv("Unsupported reranker: ".concat(str));
                        }
                        try {
                            map = new HashMap();
                            z = z2;
                        } catch (Exception e2) {
                            e = e2;
                            z = z2;
                        }
                        try {
                            map.put("MaxSuggestions", Integer.valueOf((ejjiVar.d == 2 ? (ejjh) ejjiVar.e : ejjh.b).e));
                            int i8 = ejjiVar.d;
                            int iA4 = ejjg.a((i8 == 2 ? (ejjh) ejjiVar.e : ejjh.b).k);
                            if (iA4 != 0 && iA4 == 2) {
                                ejha ejhaVar2 = (i8 == 2 ? (ejjh) ejjiVar.e : ejjh.b).d;
                                if (ejhaVar2 == null) {
                                    ejhaVar2 = ejha.a;
                                }
                                Optional optionalA = ejkuVar.a(ejhaVar2, map);
                                ejpbVarA = new ejpb(ejjiVar, optionalA.isPresent() ? new ejow(ejjiVar.d == 2 ? (ejjh) ejjiVar.e : ejjh.b, optionalA.get()) : new ejot());
                            }
                            int iA5 = ejjg.a((i8 == 2 ? (ejjh) ejjiVar.e : ejjh.b).k);
                            throw new ejkv(a.v((iA5 == 0 || iA5 == 1) ? "UNKNOWN" : "TFLITE", "Unsupported model type: "));
                        } catch (Exception e3) {
                            e = e3;
                            int iA6 = ejjc.a((ejjiVar.d == 2 ? (ejjh) ejjiVar.e : ejjh.b).l);
                            if (iA6 == 0) {
                                iA6 = 1;
                            }
                            if (iA6 - 1 != 1) {
                                throw e;
                            }
                            crfhVar2.a(e);
                            ejpbVarA = ejkp.a(ejjiVar);
                            ejpb ejpbVar2 = ejpbVarA;
                            LanguageDetectorJni languageDetectorJni = new LanguageDetectorJni();
                            ejjtVar = ejjvVar2.d;
                            if (ejjtVar == null) {
                            }
                            ejjt ejjtVar2 = ejjtVar;
                            int i9 = ejjtVar2.c;
                            iA = ejjs.a(i9);
                            int i10 = iA - 1;
                            if (iA != 0) {
                            }
                        }
                    } else {
                        locale = locale2;
                        z = z2;
                        ejpbVarA = ejkp.a(ejjiVar);
                    }
                }
                ejpb ejpbVar22 = ejpbVarA;
                LanguageDetectorJni languageDetectorJni2 = new LanguageDetectorJni();
                ejjtVar = ejjvVar2.d;
                if (ejjtVar == null) {
                    ejjtVar = ejjt.a;
                }
                ejjt ejjtVar22 = ejjtVar;
                int i92 = ejjtVar22.c;
                iA = ejjs.a(i92);
                int i102 = iA - 1;
                if (iA != 0) {
                    throw null;
                }
                if (i102 == 0) {
                    ejpbVar = ejpbVar22;
                    i = 2;
                    optionalOf = Optional.of(new ejos(ejjtVar22, ejktVar2));
                } else {
                    if (i102 != 1) {
                        int iA7 = ejjs.a(i92);
                        if (iA7 != 1) {
                            if (iA7 == 2) {
                                str = "MODEL_FILE";
                            } else if (iA7 == 3) {
                                str5 = "MODELCONFIG_NOT_SET";
                            }
                            str5 = str;
                        } else {
                            str5 = "LINGUA_MODEL_CONFIG";
                        }
                        throw new ejkv("Unrecognized SensitiveClassifierConfig model type: ".concat(str5));
                    }
                    if (i92 != 2) {
                        throw new IllegalArgumentException("SensitiveClassifierConfig doesn't have File Spec.");
                    }
                    try {
                        cdta cdtaVarI = ejlyVar.i((ejha) ejjtVar22.d);
                        try {
                            optionalOf = Optional.of(new SensitiveClassifierJni(ejjtVar22, cdtaVarI));
                            cdtaVarI.close();
                            ejpbVar = ejpbVar22;
                            i = 2;
                        } finally {
                        }
                    } catch (IOException e4) {
                        ejpbVar = ejpbVar22;
                        i = 2;
                        ((ekrd) ((ekrd) ((ekrd) SensitiveClassifierJni.a.h()).g(e4)).h("com/google/chat/smartmessaging/smartreply/android/SensitiveClassifierJni", "create", 77, "SensitiveClassifierJni.java")).t("Failed to open SensitiveClassifier File: %s", ejlx.b(ejjtVar22.c == 2 ? (ejha) ejjtVar22.d : ejha.a));
                        optionalOf = Optional.empty();
                    }
                }
                ejol ejolVar2 = (ejol) optionalOf.orElseThrow(new Supplier() { // from class: ejko
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ejkv("Cannot initialize SmartReplyLib without a sensitive classifier");
                    }
                });
                try {
                    ejha ejhaVar3 = ejjvVar2.g;
                    if (ejhaVar3 == null) {
                        ejhaVar3 = ejha.a;
                    }
                    optionalEmpty = Optional.of(new ejkq(ejhaVar3, ejlyVar, locale.toLanguageTag(), iIntValue));
                    ekphVar = ekphVar2;
                    i2 = i;
                    i3 = 1;
                } catch (Throwable th2) {
                    optionalEmpty = Optional.empty();
                    crfhVar2.a(th2);
                    if (z) {
                        throw new IllegalStateException(th2);
                    }
                    i2 = i;
                    ekphVar = ekphVar2;
                    i3 = 1;
                    ((ekrd) ((ekrd) ((ekrd) ejkp.a.i()).g(th2)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "createSmartReplyLibFromConfig", (char) 559, "SmartReplyLib.java")).q("Failed to create rewriter, proceeding");
                }
                int i11 = ekgb.d;
                ekfw ekfwVar3 = new ekfw();
                ekfwVar3.j(ekgbVarG);
                ejkj ejkjVar = ejjvVar2.f;
                if (ejkjVar == null) {
                    ejkjVar = ejkj.a;
                }
                ejkj ejkjVar2 = ejkjVar;
                try {
                    if ((ejkjVar2.b & 16) != 0) {
                        ejjz ejjzVar4 = ejjvVar2.j;
                        if (ejjzVar4 == null) {
                            ejjzVar4 = ejjz.a;
                        }
                        if (ejjzVar4.c) {
                            ejkl ejklVar = ejkjVar2.h;
                            if (ejklVar == null) {
                                ejklVar = ejkl.a;
                            }
                            ekfwVar3.h(new ejof(ejklVar, ejlyVar));
                        }
                    }
                    if ((ejkjVar2.b & i3) != 0) {
                        ejhz ejhzVar = ejkjVar2.c;
                        if (ejhzVar == null) {
                            ejhzVar = ejhz.a;
                        }
                        ekfwVar3.h(new ejog(ejhzVar, ejktVar2));
                    }
                    ekfwVar2 = ekfwVar3;
                } catch (Throwable th3) {
                    crfhVar2.a(th3);
                    if (z) {
                        throw new IllegalStateException(th3);
                    }
                    ekfwVar2 = ekfwVar3;
                    ((ekrd) ((ekrd) ((ekrd) ejkp.a.i()).g(th3)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "createSmartReplyLibFromConfig", (char) 587, "SmartReplyLib.java")).q("Failed to create hobbes adapter");
                }
                if ((ejkjVar2.b & 2) != 0) {
                    ejjz ejjzVar5 = ejjvVar2.j;
                    if (ejjzVar5 == null) {
                        ejjzVar5 = ejjz.a;
                    }
                    boolean z3 = ejjzVar5.b;
                    ejjx ejjxVar = ejjvVar2.k;
                    if (ejjxVar == null) {
                        ejjxVar = ejjx.a;
                    }
                    boolean z4 = ejjxVar.c;
                    ejjx ejjxVar2 = ejjvVar2.k;
                    if (ejjxVar2 == null) {
                        ejjxVar2 = ejjx.a;
                    }
                    boolean z5 = ejjxVar2.e;
                    ejqd ejqdVar = ejqd.a;
                    ejqc ejqcVar = (ejqc) ejqdVar.createBuilder();
                    ekfw ekfwVar4 = new ekfw();
                    int i12 = i3;
                    optional = optionalEmpty;
                    ejolVar = ejolVar2;
                    int i13 = 4;
                    crfh crfhVar3 = crfhVar2;
                    if (ejkjVar2.f.size() != 0 || (ejkjVar2.b & 4) == 0) {
                        context = context3;
                        ekfwVar4.j(ejkjVar2.f);
                    } else {
                        context = context3;
                        ((ekrd) ((ekrd) ejkp.a.j()).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "createTemplater", 135, "SmartReplyLib.java")).q("Singular template field deprecated, use repeated one.");
                        ejha ejhaVar4 = ejkjVar2.e;
                        if (ejhaVar4 == null) {
                            ejhaVar4 = ejha.a;
                        }
                        ekfwVar4.h(ejhaVar4);
                    }
                    ekgb ekgbVarG2 = ekfwVar4.g();
                    int i14 = ((ekoe) ekgbVarG2).c;
                    String str6 = "file:";
                    int i15 = 0;
                    while (i15 < i14) {
                        int i16 = i15;
                        ejha ejhaVar5 = (ejha) ekgbVarG2.get(i15);
                        ekgb ekgbVar = ekgbVarG2;
                        try {
                            inputStreamF = ejlyVar.f(ejhaVar5);
                        } catch (Exception e5) {
                            e = e5;
                            ejhaVar = ejhaVar5;
                        }
                        try {
                            evtg evtgVar = ((ejqd) evsn.parseFrom(ejqdVar, inputStreamF)).b;
                            ejqcVar.copyOnWrite();
                            ejhaVar = ejhaVar5;
                            try {
                                ejqd ejqdVar2 = (ejqd) ejqcVar.instance;
                                ejqdVar2.a();
                                evpz.addAll(evtgVar, ejqdVar2.b);
                                if (inputStreamF != null) {
                                    try {
                                        inputStreamF.close();
                                    } catch (Exception e6) {
                                        e = e6;
                                        ((ekrd) ((ekrd) ((ekrd) ejkp.a.j()).g(e)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "createTemplater", 147, "SmartReplyLib.java")).t("Failed to load templater from file: %s", ejlx.b(ejhaVar));
                                        i15 = i16 + 1;
                                        ekgbVarG2 = ekgbVar;
                                    }
                                }
                                i15 = i16 + 1;
                                ekgbVarG2 = ekgbVar;
                            } catch (Throwable th4) {
                                th = th4;
                                Throwable th5 = th;
                                if (inputStreamF != null) {
                                    try {
                                        inputStreamF.close();
                                    } catch (Throwable th6) {
                                        th5.addSuppressed(th6);
                                    }
                                }
                                throw th5;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            ejhaVar = ejhaVar5;
                        }
                    }
                    ejqd ejqdVar3 = (ejqd) ejqcVar.build();
                    ekrg ekrgVar = ejqi.a;
                    ekgc ekgcVar = new ekgc();
                    if (z3) {
                        ejqc ejqcVar2 = (ejqc) ejqdVar3.toBuilder();
                        ejqcVar2.a(ejqi.b);
                        ejqcVar2.a(ejqi.c);
                        ejqcVar2.a(ejqi.d);
                        ejqcVar2.a(ejqi.e);
                        ejqdVar3 = (ejqd) ejqcVar2.build();
                    }
                    for (ejqb ejqbVar : ejqdVar3.b) {
                        if ((ejqbVar.b & 8) == 0 || (iB = ezaq.b(ejqbVar.h)) == 0) {
                            iB = i2;
                        }
                        ekgi ekgiVar = new ekgi();
                        Iterator it4 = ejqbVar.g.iterator();
                        while (it4.hasNext()) {
                            ejpz ejpzVar = (ejpz) it4.next();
                            String str7 = ejpzVar.b;
                            ekhv ekhvVar = new ekhv();
                            Iterator it5 = it4;
                            ekhv ekhvVar2 = new ekhv();
                            ekhvVar.j(ejpzVar.c);
                            ekhvVar2.j(ejpzVar.d);
                            ekgiVar.i(str7, new ejpx(ekhvVar.g(), ekhvVar2.g()));
                            it4 = it5;
                            ejktVar2 = ejktVar2;
                        }
                        ejkt ejktVar3 = ejktVar2;
                        ejqe ejqeVar = new ejqe(ejqbVar, ekgiVar.c(), iB, z4);
                        Iterator<E> it6 = ejqbVar.f.iterator();
                        while (it6.hasNext()) {
                            ekgcVar.b((String) it6.next(), ejqeVar);
                        }
                        ejktVar2 = ejktVar3;
                    }
                    ejkt ejktVar4 = ejktVar2;
                    ejqi ejqiVar = new ejqi(new ejpw(), ekgcVar.a(), z3, z5);
                    ejir ejirVar = ejkjVar2.d;
                    if (ejirVar == null) {
                        ejirVar = ejir.a;
                    }
                    Iterator it7 = ejirVar.b.iterator();
                    while (it7.hasNext()) {
                        ejip ejipVar = (ejip) it7.next();
                        ekfw ekfwVar5 = new ekfw();
                        Iterator it8 = ejipVar.b.iterator();
                        while (it8.hasNext()) {
                            ejit ejitVar2 = (ejit) it8.next();
                            try {
                                ejjz ejjzVar6 = ejjvVar2.j;
                                if (ejjzVar6 == null) {
                                    try {
                                        ejjzVar6 = ejjz.a;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        it = it8;
                                        crfhVar = crfhVar3;
                                        context2 = context;
                                        str2 = str6;
                                        ejktVar = ejktVar4;
                                        it2 = it7;
                                        crfhVar.a(th);
                                        if (!z) {
                                        }
                                    }
                                }
                                ejjzVar = ejjzVar6;
                                ejitVar = ejitVar2;
                            } catch (Throwable th9) {
                                th = th9;
                                it = it8;
                                context2 = context;
                                str2 = str6;
                                ejktVar = ejktVar4;
                                it2 = it7;
                            }
                            while (ejitVar != null) {
                                try {
                                    try {
                                        i5 = ejitVar.c;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        it = it8;
                                        context2 = context;
                                        str2 = str6;
                                        ejktVar = ejktVar4;
                                        it2 = it7;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    it = it8;
                                    ejjzVar2 = ejjzVar;
                                    context2 = context;
                                    str2 = str6;
                                    ejktVar = ejktVar4;
                                    it2 = it7;
                                }
                                if (i5 == 6) {
                                    InputStream inputStreamF2 = ejlyVar.f((ejha) ejitVar.d);
                                    try {
                                        ejno ejnoVar = new ejno((ejhj) evsn.parseFrom(ejhj.a, inputStreamF2));
                                        if (inputStreamF2 != null) {
                                            inputStreamF2.close();
                                        }
                                        it = it8;
                                        objC = ejnoVar;
                                        i4 = i13;
                                        context2 = context;
                                        str2 = str6;
                                        ejktVar = ejktVar4;
                                    } catch (Throwable th11) {
                                        if (inputStreamF2 == null) {
                                            throw th11;
                                        }
                                        try {
                                            inputStreamF2.close();
                                        } catch (Throwable th12) {
                                            th11.addSuppressed(th12);
                                        }
                                        throw th11;
                                    }
                                } else if (i5 == i13) {
                                    try {
                                        try {
                                            InputStream inputStreamF3 = ejlyVar.f((ejha) ejitVar.d);
                                            try {
                                                ejnn ejnnVar = (ejnn) evsn.parseFrom(ejnn.a, inputStreamF3);
                                                if (inputStreamF3 != null) {
                                                    inputStreamF3.close();
                                                }
                                                objC = ejni.c(ejnnVar, ejlyVar, ejjzVar.d);
                                                it = it8;
                                                context2 = context;
                                                str2 = str6;
                                                ejktVar = ejktVar4;
                                                i4 = 4;
                                            } catch (Throwable th13) {
                                                if (inputStreamF3 != null) {
                                                    try {
                                                        inputStreamF3.close();
                                                    } catch (Throwable th14) {
                                                        th13.addSuppressed(th14);
                                                    }
                                                }
                                                throw th13;
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            it = it8;
                                            crfhVar = crfhVar3;
                                            context2 = context;
                                            str2 = str6;
                                            ejktVar = ejktVar4;
                                            i13 = 4;
                                            it2 = it7;
                                            crfhVar.a(th);
                                            if (!z) {
                                            }
                                        }
                                    } catch (IOException e8) {
                                        throw new ejkv("Could not open input stream", (Exception) e8);
                                    }
                                } else if (i5 == 7) {
                                    try {
                                        try {
                                            ejih ejihVar = (ejih) ejitVar.d;
                                            if (ejihVar == null) {
                                                throw new ejkv("LinguaModel: config is null.");
                                            }
                                            if ((ejihVar.b & 1) == 0) {
                                                throw new ejkv("LinguaModel: cannot initialize without a model file.");
                                            }
                                            ekgi ekgiVar2 = new ekgi();
                                            ekgi ekgiVar3 = new ekgi();
                                            Iterator it9 = ejihVar.e.iterator();
                                            while (it9.hasNext()) {
                                                ejig ejigVar = (ejig) it9.next();
                                                ekgiVar2.i(ejigVar.c, Integer.valueOf(ejigVar.d));
                                                if ((ejigVar.b & 4) != 0) {
                                                    Iterator it10 = it9;
                                                    ekgiVar3.i(ejigVar.c, Double.valueOf(ejigVar.e));
                                                    it9 = it10;
                                                }
                                            }
                                            ejij ejijVar = ejihVar.h;
                                            if (ejijVar == null) {
                                                ejijVar = ejij.a;
                                            }
                                            if (ejijVar.b) {
                                                try {
                                                    ejktVar = ejktVar4;
                                                    try {
                                                        try {
                                                            ejmr ejmrVar = new ejmr(ejktVar, ejihVar);
                                                            ejmtVar = new ejlb(ejmrVar, ejmrVar.a());
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                            it2 = it7;
                                                            it = it8;
                                                            crfhVar = crfhVar3;
                                                            context2 = context;
                                                            str2 = str6;
                                                            i13 = 4;
                                                            crfhVar.a(th);
                                                            if (!z) {
                                                            }
                                                        }
                                                    } catch (Exception e9) {
                                                        e = e9;
                                                        it2 = it7;
                                                        it = it8;
                                                        ejjzVar2 = ejjzVar;
                                                        context2 = context;
                                                        str2 = str6;
                                                        try {
                                                            i2 = 2;
                                                            if ((ejitVar.b & 2) == 0) {
                                                            }
                                                        } catch (Throwable th17) {
                                                            th = th17;
                                                            i4 = 4;
                                                            i2 = 2;
                                                        }
                                                    }
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    ejktVar = ejktVar4;
                                                }
                                            } else {
                                                ejktVar = ejktVar4;
                                                int iA8 = ejil.a(ejihVar.g);
                                                if (iA8 == 0) {
                                                    iA8 = i2;
                                                }
                                                ejha ejhaVar6 = ejihVar.c;
                                                if (ejhaVar6 == null) {
                                                    ejhaVar6 = ejha.a;
                                                }
                                                ejmtVar = new ejmt(ejktVar.b(iA8, ejhaVar6));
                                            }
                                            ejkz ejkzVar = ejmtVar;
                                            try {
                                                ekgp ekgpVarC = ekgiVar2.c();
                                                ekgp ekgpVarC2 = ekgiVar3.c();
                                                ekgi ekgiVar4 = new ekgi();
                                                for (ejie ejieVar : ejihVar.d) {
                                                    if (ejieVar.c == i2) {
                                                        String str8 = ejieVar.e;
                                                        Integer num = (Integer) ejieVar.d;
                                                        num.intValue();
                                                        ekgiVar4.i(str8, num);
                                                    }
                                                    if (ejieVar.c == 3) {
                                                        String str9 = ejieVar.e;
                                                        Float f = (Float) ejieVar.d;
                                                        f.floatValue();
                                                        ekgiVar4.i(str9, f);
                                                    }
                                                    if (ejieVar.c == 4) {
                                                        String str10 = ejieVar.e;
                                                        Boolean bool = (Boolean) ejieVar.d;
                                                        bool.booleanValue();
                                                        ekgiVar4.i(str10, bool);
                                                    }
                                                    i2 = 2;
                                                }
                                                ejmu ejmuVar = new ejmu(ejkzVar, ekgpVarC, ekgpVarC2, ekgiVar4.c(), ejihVar.f, ejihVar.j, ejihVar.i);
                                                it2 = it7;
                                                it = it8;
                                                context2 = context;
                                                str2 = str6;
                                                objC = ejmuVar;
                                                i4 = 4;
                                                i2 = 2;
                                                break;
                                            } catch (Throwable th19) {
                                                th = th19;
                                                it2 = it7;
                                                it = it8;
                                                crfhVar = crfhVar3;
                                                context2 = context;
                                                str2 = str6;
                                                i2 = 2;
                                                i13 = 4;
                                                crfhVar.a(th);
                                                if (!z) {
                                                }
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            ejktVar = ejktVar4;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        ejktVar = ejktVar4;
                                    }
                                } else {
                                    ejktVar = ejktVar4;
                                    if (i5 == 9) {
                                        objC = ejni.c((ejnn) ejitVar.d, ejlyVar, ejjzVar.d);
                                        it2 = it7;
                                        it = it8;
                                        context2 = context;
                                        str2 = str6;
                                        i4 = 4;
                                        i2 = 2;
                                        break;
                                    }
                                    if (i5 == 12) {
                                        try {
                                            ejhr ejhrVar = (ejhr) ejitVar.d;
                                            ejha ejhaVar7 = ejhrVar.b;
                                            if (ejhaVar7 == null) {
                                                ejhaVar7 = ejha.a;
                                            }
                                            try {
                                                elee eleeVar = new elee();
                                                try {
                                                    InputStream inputStreamF4 = ejlyVar.f(ejhaVar7);
                                                    j = 0;
                                                    try {
                                                        sqc sqcVar = (sqc) evsn.parseFrom(sqc.a, inputStreamF4, evrr.a());
                                                        if (inputStreamF4 != null) {
                                                            try {
                                                                inputStreamF4.close();
                                                                try {
                                                                    sqbVar = (sqb) sqc.a.createBuilder();
                                                                    for (sqa sqaVar : sqcVar.b) {
                                                                        try {
                                                                            Iterator it11 = it7;
                                                                            try {
                                                                                spz spzVar = (spz) sqa.a.createBuilder(sqaVar);
                                                                                if (sqaVar.b.isEmpty()) {
                                                                                    it3 = it8;
                                                                                    ejjzVar3 = ejjzVar;
                                                                                    str4 = str6;
                                                                                } else {
                                                                                    String str11 = sqaVar.b;
                                                                                    ejgz ejgzVar = (ejgz) ejha.a.createBuilder(ejhaVar7);
                                                                                    it3 = it8;
                                                                                    try {
                                                                                        if ((ejhaVar7.b & 1) != 0) {
                                                                                            try {
                                                                                                ejhc ejhcVar = ejhaVar7.c;
                                                                                                if (ejhcVar == null) {
                                                                                                    try {
                                                                                                        ejhcVar = ejhc.a;
                                                                                                    } catch (Throwable th21) {
                                                                                                        th = th21;
                                                                                                        try {
                                                                                                            try {
                                                                                                                eleeVar.close();
                                                                                                                throw th;
                                                                                                            } catch (Throwable th22) {
                                                                                                                th.addSuppressed(th22);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (Throwable th23) {
                                                                                                            th = th23;
                                                                                                            jNativeCreate = j;
                                                                                                            if (jNativeCreate != j) {
                                                                                                            }
                                                                                                            throw new ejkv("Failed to open resources: ".concat(String.valueOf(th.getMessage())), th);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                ejjzVar3 = ejjzVar;
                                                                                                try {
                                                                                                    ejhb ejhbVar = (ejhb) ejhc.a.createBuilder(ejhcVar);
                                                                                                    ejhbVar.copyOnWrite();
                                                                                                    ejhc ejhcVar2 = (ejhc) ejhbVar.instance;
                                                                                                    str11.getClass();
                                                                                                    ejhcVar2.b |= 1;
                                                                                                    ejhcVar2.c = str11;
                                                                                                    ejgzVar.copyOnWrite();
                                                                                                    ejha ejhaVar8 = (ejha) ejgzVar.instance;
                                                                                                    ejhc ejhcVar3 = (ejhc) ejhbVar.build();
                                                                                                    ejhcVar3.getClass();
                                                                                                    ejhaVar8.c = ejhcVar3;
                                                                                                    ejhaVar8.b |= 1;
                                                                                                } catch (Throwable th24) {
                                                                                                    th = th24;
                                                                                                    th = th;
                                                                                                    eleeVar.close();
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Throwable th25) {
                                                                                                th = th25;
                                                                                            }
                                                                                        } else {
                                                                                            ejjzVar3 = ejjzVar;
                                                                                        }
                                                                                        try {
                                                                                            if ((ejhaVar7.b & 2) != 0) {
                                                                                                String absolutePath = new File(new File(ejhaVar7.d).getParentFile(), str11).getAbsolutePath();
                                                                                                ejgzVar.copyOnWrite();
                                                                                                ejha ejhaVar9 = (ejha) ejgzVar.instance;
                                                                                                absolutePath.getClass();
                                                                                                ejhaVar9.b |= 2;
                                                                                                ejhaVar9.d = absolutePath;
                                                                                            }
                                                                                            cdta cdtaVarI2 = ejlyVar.i((ejha) ejgzVar.build());
                                                                                            eleeVar.a(cdtaVarI2);
                                                                                            strA = cdtaVarI2.a();
                                                                                            str4 = str6;
                                                                                        } catch (Throwable th26) {
                                                                                            th = th26;
                                                                                            th = th;
                                                                                            eleeVar.close();
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th27) {
                                                                                        th = th27;
                                                                                        th = th;
                                                                                        eleeVar.close();
                                                                                        throw th;
                                                                                    }
                                                                                    try {
                                                                                        if (!strA.startsWith(str4) && !strA.startsWith("fd:")) {
                                                                                            strA = str4.concat(String.valueOf(strA));
                                                                                        }
                                                                                        spzVar.copyOnWrite();
                                                                                        sqa sqaVar2 = (sqa) spzVar.instance;
                                                                                        strA.getClass();
                                                                                        sqaVar2.c = strA;
                                                                                    } catch (Throwable th28) {
                                                                                        th = th28;
                                                                                        th = th;
                                                                                        eleeVar.close();
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                sqbVar.copyOnWrite();
                                                                                sqc sqcVar2 = (sqc) sqbVar.instance;
                                                                                sqa sqaVar3 = (sqa) spzVar.build();
                                                                                sqaVar3.getClass();
                                                                                evtg evtgVar2 = sqcVar2.b;
                                                                                if (!evtgVar2.c()) {
                                                                                    sqcVar2.b = evsn.mutableCopy(evtgVar2);
                                                                                }
                                                                                sqcVar2.b.add(sqaVar3);
                                                                                str6 = str4;
                                                                                it7 = it11;
                                                                                it8 = it3;
                                                                                ejjzVar = ejjzVar3;
                                                                            } catch (Throwable th29) {
                                                                                th = th29;
                                                                                th = th;
                                                                                eleeVar.close();
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th30) {
                                                                            th = th30;
                                                                        }
                                                                    }
                                                                    it2 = it7;
                                                                    it = it8;
                                                                    ejjzVar2 = ejjzVar;
                                                                    str2 = str6;
                                                                    try {
                                                                        jNativeCreate = IntentClassifierJni.nativeCreate(((sqc) sqbVar.build()).toByteArray());
                                                                        try {
                                                                            eleeVar.close();
                                                                            if (jNativeCreate != 0) {
                                                                                throw new ejkv("Failed to initialize the native Intent Classifier");
                                                                            }
                                                                            try {
                                                                                ejmg ejmgVar = new ejmg(jNativeCreate);
                                                                                ekgc ekgcVar2 = new ekgc();
                                                                                for (ejhq ejhqVar : ejhrVar.f) {
                                                                                    try {
                                                                                        sqr sqrVarB = sqr.b(ejhqVar.b);
                                                                                        if (sqrVarB == null) {
                                                                                            sqrVarB = sqr.INTENT_UNDEFINED;
                                                                                        }
                                                                                        ekgcVar2.b(sqrVarB, ejhqVar);
                                                                                    } catch (Exception e11) {
                                                                                        e = e11;
                                                                                        context2 = context;
                                                                                        i2 = 2;
                                                                                        if ((ejitVar.b & 2) == 0) {
                                                                                        }
                                                                                    } catch (Throwable th31) {
                                                                                        th = th31;
                                                                                        crfhVar = crfhVar3;
                                                                                        context2 = context;
                                                                                        i2 = 2;
                                                                                        i13 = 4;
                                                                                        crfhVar.a(th);
                                                                                        if (!z) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                ekgi ekgiVar5 = new ekgi();
                                                                                ekgi ekgiVar6 = new ekgi();
                                                                                for (ejhn ejhnVar : ejhrVar.g) {
                                                                                    int i17 = ejhnVar.b;
                                                                                    int i18 = i17 != 0 ? i17 != i12 ? i17 != 2 ? 0 : 2 : 1 : 3;
                                                                                    ejmg ejmgVar2 = ejmgVar;
                                                                                    int i19 = i18 - 1;
                                                                                    if (i18 == 0) {
                                                                                        throw null;
                                                                                    }
                                                                                    if (i19 == 0) {
                                                                                        if (i17 != 1 || (eyzyVarB = eyzy.b(((Integer) ejhnVar.c).intValue())) == null) {
                                                                                            eyzyVarB = eyzy.UNSPECIFIED;
                                                                                        }
                                                                                        ekgiVar5.i(eyzyVarB, Float.valueOf(ejhnVar.d));
                                                                                    } else if (i19 != 1) {
                                                                                        i12 = 1;
                                                                                        ejmgVar = ejmgVar2;
                                                                                    } else {
                                                                                        String str12 = "";
                                                                                        if (i17 == 2) {
                                                                                            try {
                                                                                                str12 = (String) ejhnVar.c;
                                                                                            } catch (Exception e12) {
                                                                                                e = e12;
                                                                                                context2 = context;
                                                                                                i12 = 1;
                                                                                                i2 = 2;
                                                                                                if ((ejitVar.b & 2) == 0) {
                                                                                                }
                                                                                            } catch (Throwable th32) {
                                                                                                th = th32;
                                                                                                crfhVar = crfhVar3;
                                                                                                context2 = context;
                                                                                                i12 = 1;
                                                                                                i2 = 2;
                                                                                                i13 = 4;
                                                                                                crfhVar.a(th);
                                                                                                if (!z) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        ekgiVar6.i(str12, Float.valueOf(ejhnVar.d));
                                                                                    }
                                                                                    ejmgVar = ejmgVar2;
                                                                                    i12 = 1;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        ejmf ejmfVar = new ejmf(ejmgVar, ejhrVar.e, ejhrVar.c, ejhrVar.d, ekgcVar2.a(), ejhrVar.h, ekgiVar5.c(), ekgiVar6.c());
                                                                                        context2 = context;
                                                                                        objC = ejmfVar;
                                                                                        i4 = 4;
                                                                                        i12 = 1;
                                                                                        i2 = 2;
                                                                                        break;
                                                                                    } catch (Throwable th33) {
                                                                                        th = th33;
                                                                                        crfhVar = crfhVar3;
                                                                                        context2 = context;
                                                                                        i12 = 1;
                                                                                        i2 = 2;
                                                                                        i13 = 4;
                                                                                        crfhVar.a(th);
                                                                                        if (!z) {
                                                                                            throw new IllegalStateException(th);
                                                                                        }
                                                                                        ((ekrd) ((ekrd) ((ekrd) ejkp.a.i()).g(th)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "createSmartReplyLibFromConfig", (char) 615, "SmartReplyLib.java")).q("Failed to create message stream interpreter, proceeding");
                                                                                        context = context2;
                                                                                        str6 = str2;
                                                                                        crfhVar3 = crfhVar;
                                                                                        it7 = it2;
                                                                                        it8 = it;
                                                                                        ejjvVar2 = ejjvVar;
                                                                                        ejktVar4 = ejktVar;
                                                                                    }
                                                                                } catch (Exception e13) {
                                                                                    e = e13;
                                                                                    context2 = context;
                                                                                    i12 = 1;
                                                                                    i2 = 2;
                                                                                    if ((ejitVar.b & 2) == 0) {
                                                                                    }
                                                                                }
                                                                            } catch (Exception e14) {
                                                                                e = e14;
                                                                                context2 = context;
                                                                                i12 = 1;
                                                                                i2 = 2;
                                                                                if ((ejitVar.b & 2) == 0) {
                                                                                }
                                                                            } catch (Throwable th34) {
                                                                                th = th34;
                                                                                crfhVar = crfhVar3;
                                                                                context2 = context;
                                                                                i12 = 1;
                                                                                i2 = 2;
                                                                                i13 = 4;
                                                                                crfhVar.a(th);
                                                                                if (!z) {
                                                                                }
                                                                            }
                                                                        } catch (Throwable th35) {
                                                                            th = th35;
                                                                            if (jNativeCreate != j) {
                                                                                IntentClassifierJni.nativeDestroy(jNativeCreate);
                                                                            }
                                                                            throw new ejkv("Failed to open resources: ".concat(String.valueOf(th.getMessage())), th);
                                                                        }
                                                                    } catch (Throwable th36) {
                                                                        th = th36;
                                                                        th = th;
                                                                        eleeVar.close();
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th37) {
                                                                    th = th37;
                                                                }
                                                            } catch (Throwable th38) {
                                                                th = th38;
                                                                eleeVar.close();
                                                                throw th;
                                                            }
                                                        } else {
                                                            sqbVar = (sqb) sqc.a.createBuilder();
                                                            while (r12.hasNext()) {
                                                            }
                                                            it2 = it7;
                                                            it = it8;
                                                            ejjzVar2 = ejjzVar;
                                                            str2 = str6;
                                                            jNativeCreate = IntentClassifierJni.nativeCreate(((sqc) sqbVar.build()).toByteArray());
                                                            eleeVar.close();
                                                            if (jNativeCreate != 0) {
                                                            }
                                                        }
                                                    } catch (Throwable th39) {
                                                        if (inputStreamF4 == null) {
                                                            throw th39;
                                                        }
                                                        try {
                                                            try {
                                                                inputStreamF4.close();
                                                                throw th39;
                                                            } catch (Throwable th40) {
                                                                th39.addSuppressed(th40);
                                                                throw th39;
                                                            }
                                                        } catch (Throwable th41) {
                                                            th = th41;
                                                            th = th;
                                                            eleeVar.close();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th42) {
                                                    th = th42;
                                                    j = 0;
                                                }
                                            } catch (Throwable th43) {
                                                th = th43;
                                                j = 0;
                                            }
                                        } catch (Exception e15) {
                                            e = e15;
                                            it2 = it7;
                                            it = it8;
                                            ejjzVar2 = ejjzVar;
                                            str2 = str6;
                                        } catch (Throwable th44) {
                                            th = th44;
                                            it2 = it7;
                                            it = it8;
                                            str2 = str6;
                                        }
                                    } else {
                                        it2 = it7;
                                        it = it8;
                                        ejjzVar2 = ejjzVar;
                                        str2 = str6;
                                        if (i5 != 13) {
                                            throw new ejkv("Could not create model from config with missing or unknown model type.");
                                        }
                                        try {
                                            ejin ejinVar = (ejin) ejitVar.d;
                                            if (ejinVar == null) {
                                                throw new ejkv("MediapipeTextClassifierModel: config is null.");
                                            }
                                            i12 = 1;
                                            if ((ejinVar.b & 1) == 0) {
                                                throw new ejkv("MediapipeTextClassifierModel: cannot initialize without a model file.");
                                            }
                                            try {
                                                context2 = context;
                                                try {
                                                    objC = new ejmy(context2, ejinVar, ejlyVar);
                                                    i4 = 4;
                                                    i2 = 2;
                                                    break;
                                                } catch (Exception e16) {
                                                    e = e16;
                                                } catch (Throwable th45) {
                                                    th = th45;
                                                    crfhVar = crfhVar3;
                                                    i2 = 2;
                                                    i13 = 4;
                                                    crfhVar.a(th);
                                                    if (!z) {
                                                    }
                                                }
                                            } catch (Exception e17) {
                                                e = e17;
                                                context2 = context;
                                            } catch (Throwable th46) {
                                                th = th46;
                                                context2 = context;
                                            }
                                        } catch (Throwable th47) {
                                            th = th47;
                                            context2 = context;
                                            i12 = 1;
                                        }
                                    }
                                    i2 = 2;
                                    if ((ejitVar.b & 2) == 0) {
                                        try {
                                            ejitVar = ejitVar.e;
                                            if (ejitVar == null) {
                                                ejitVar = ejit.a;
                                            }
                                            context = context2;
                                            str6 = str2;
                                            it7 = it2;
                                            it8 = it;
                                            ejjzVar = ejjzVar2;
                                            i13 = 4;
                                            ejktVar4 = ejktVar;
                                        } catch (Throwable th48) {
                                            th = th48;
                                            crfhVar = crfhVar3;
                                            i13 = 4;
                                            crfhVar.a(th);
                                            if (!z) {
                                            }
                                        }
                                    } else {
                                        try {
                                            int i20 = ejitVar.c;
                                            if (i20 == 0) {
                                                i4 = 4;
                                                str3 = "MODELCONFIG_NOT_SET";
                                            } else if (i20 != 9) {
                                                i4 = 4;
                                                str3 = i20 != 4 ? i20 != 5 ? i20 != 6 ? i20 != 7 ? i20 != 12 ? i20 != 13 ? "null" : "MEDIAPIPE_TEXT_CLASSIFIER_CONFIG" : "ASSISTANT_MODEL_CONFIG" : "LINGUA_MODEL_CONFIG" : "REGEXP_MODEL_FILE" : "GINA_MODEL_FILE" : "PUMPKIN_MODEL_FILE";
                                            } else {
                                                i4 = 4;
                                                str3 = "PUMPKIN_MODEL_CONFIG";
                                            }
                                            throw new ejkv("Could not create model: ".concat(str3), e);
                                        } catch (Throwable th49) {
                                            th = th49;
                                            i4 = 4;
                                            i13 = i4;
                                            crfhVar = crfhVar3;
                                            crfhVar.a(th);
                                            if (!z) {
                                            }
                                        }
                                    }
                                }
                                it2 = it7;
                            }
                            it = it8;
                            i4 = i13;
                            context2 = context;
                            str2 = str6;
                            ejktVar = ejktVar4;
                            it2 = it7;
                            objC = null;
                            if (objC != null) {
                                try {
                                    ekfwVar5.h(objC);
                                } catch (Throwable th50) {
                                    th = th50;
                                    i13 = i4;
                                    crfhVar = crfhVar3;
                                    crfhVar.a(th);
                                    if (!z) {
                                    }
                                }
                            }
                            context = context2;
                            str6 = str2;
                            i13 = i4;
                            it7 = it2;
                            it8 = it;
                            ejjvVar2 = ejjvVar;
                            ejktVar4 = ejktVar;
                        }
                        crfh crfhVar4 = crfhVar3;
                        Context context4 = context;
                        String str13 = str6;
                        ejkt ejktVar5 = ejktVar4;
                        Iterator it12 = it7;
                        ekgb ekgbVarG3 = ekfwVar5.g();
                        if (!ekgbVarG3.isEmpty()) {
                            ekfwVar2.h(new ejoi(ekgbVarG3, ejqiVar));
                        }
                        context = context4;
                        str6 = str13;
                        crfhVar3 = crfhVar4;
                        it7 = it12;
                        ejjvVar2 = ejjvVar;
                        ejktVar4 = ejktVar5;
                    }
                    crfhVar2 = crfhVar3;
                } else {
                    optional = optionalEmpty;
                    ejolVar = ejolVar2;
                }
                ekfw ekfwVar6 = ekfwVar2;
                if ((ejkjVar2.b & 8) != 0) {
                    ejkf ejkfVar = ejkjVar2.g;
                    if (ejkfVar == null) {
                        ejkfVar = ejkf.a;
                    }
                    ekfwVar6.h(new ejon(ejkfVar.c));
                }
                if (ejkjVar2.i) {
                    ekfwVar6.h(new ejoo());
                }
                if (ejkjVar2.j) {
                    ekfwVar6.h(new ejok());
                }
                ejkd ejkdVar = ejkjVar2.k;
                if (ejkdVar == null) {
                    ejkdVar = ejkd.a;
                }
                if (ejkdVar.c) {
                    ejkd ejkdVar2 = ejkjVar2.k;
                    if (ejkdVar2 == null) {
                        ejkdVar2 = ejkd.a;
                    }
                    ekfwVar6.h(new ejom(ejkdVar2.d));
                }
                ejkp ejkpVar = new ejkp(ejpbVar, ejjvVar, optional, languageDetectorJni2, ejolVar, ekfwVar6.g(), ekphVar, crfhVar2);
                auvw.k(this.z, null, null, new crfs(this, null), 3);
                return ejkpVar;
            } catch (Exception e18) {
                e = e18;
                crfhVar2.a(e);
                if (z) {
                    throw new ejkv(e);
                }
                throw new IllegalStateException(e);
            }
        } catch (Exception e19) {
            e = e19;
            crfhVar2.a(e);
            if (z) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, MessageCoreData messageCoreData, ekfw ekfwVar, fcxy fcxyVar) {
        crfo crfoVar;
        eieu eieuVar;
        aioz aiozVar;
        if (fcxyVar instanceof crfo) {
            crfoVar = (crfo) fcxyVar;
            int i = crfoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crfoVar.c = i - Integer.MIN_VALUE;
            } else {
                crfoVar = new crfo(this, fcxyVar);
            }
        }
        Object obj = crfoVar.a;
        Object obj2 = fcyl.a;
        int i2 = crfoVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("SmartSuggestionRequesterImpl#createGetSuggestionsRequest");
            try {
                aioz aiozVarA = ((aioy) this.g.b()).a();
                crfoVar.d = ekfwVar;
                crfoVar.f = eieuVarH;
                crfoVar.e = aiozVarA;
                crfoVar.c = 1;
                Object objE = e(list, messageCoreData, crfoVar);
                if (objE == obj2) {
                    return obj2;
                }
                eieuVar = eieuVarH;
                obj = objE;
                aiozVar = aiozVarA;
            } catch (Throwable th) {
                th = th;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aiozVar = crfoVar.e;
            eieuVar = crfoVar.f;
            ekfwVar = crfoVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        ezcy ezcyVar = (ezcy) obj;
        ekfwVar.h(k(5, aiozVar.a()));
        fczl.a(eieuVar, null);
        return ezcyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(List list, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        crfq crfqVar;
        if (fcxyVar instanceof crfq) {
            crfqVar = (crfq) fcxyVar;
            int i = crfqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crfqVar.c = i - Integer.MIN_VALUE;
            } else {
                crfqVar = new crfq(this, fcxyVar);
            }
        }
        Object objA = crfqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crfqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.c);
            crfp crfpVar = new crfp(null, this, messageCoreData, list);
            crfqVar.c = 1;
            objA = fdin.a(fcyhVarA, crfpVar, crfqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(List list, fcxy fcxyVar) throws Throwable {
        crfw crfwVar;
        crap crapVar;
        aioz aiozVarA;
        MessageCoreData messageCoreData;
        ekfw ekfwVar;
        boolean z;
        ekfw ekfwVar2;
        aioz aiozVar;
        MessageCoreData messageCoreData2;
        crap crapVar2;
        ekfw ekfwVar3;
        crap crapVar3;
        ejlu ejluVar;
        MessageCoreData messageCoreData3;
        aioz aiozVar2;
        boolean z2;
        List list2 = list;
        if (fcxyVar instanceof crfw) {
            crfwVar = (crfw) fcxyVar;
            int i = crfwVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                crfwVar.i = i - Integer.MIN_VALUE;
            } else {
                crfwVar = new crfw(this, fcxyVar);
            }
        }
        crfw crfwVar2 = crfwVar;
        Object objA = crfwVar2.g;
        fcyl fcylVar = fcyl.a;
        int i2 = crfwVar2.i;
        if (i2 == 0) {
            fctl.b(objA);
            crapVar = new crap();
            int i3 = ekgb.d;
            ekfw ekfwVar4 = new ekfw();
            if (list2.isEmpty()) {
                return crapVar.a();
            }
            aiozVarA = ((aioy) this.g.b()).a();
            messageCoreData = (MessageCoreData) list2.get(0);
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            conversationIdTypeA.getClass();
            crfwVar2.a = list2;
            crfwVar2.b = crapVar;
            crfwVar2.c = ekfwVar4;
            crfwVar2.d = aiozVarA;
            crfwVar2.e = messageCoreData;
            crfwVar2.i = 1;
            Object objE = ((crej) this.b.b()).f() ? ((crif) this.v.b()).e(conversationIdTypeA, crfwVar2) : true;
            if (objE != fcylVar) {
                Object obj = objE;
                ekfwVar = ekfwVar4;
                objA = obj;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objA);
                    return objA;
                }
                boolean z3 = crfwVar2.f;
                ejlu ejluVar2 = (ejlu) crfwVar2.e;
                MessageCoreData messageCoreData4 = (MessageCoreData) crfwVar2.d;
                aioz aiozVar3 = (aioz) crfwVar2.c;
                ekfw ekfwVar5 = (ekfw) crfwVar2.b;
                crap crapVar4 = (crap) crfwVar2.a;
                fctl.b(objA);
                ejluVar = ejluVar2;
                messageCoreData3 = messageCoreData4;
                aiozVar2 = aiozVar3;
                ekfwVar3 = ekfwVar5;
                crapVar3 = crapVar4;
                z2 = z3;
                fcyh fcyhVarA = eicg.a(this.y);
                crfv crfvVar = new crfv(null, this, ekfwVar3, aiozVar2, crapVar3, (ezda) objA, z2, ejluVar, messageCoreData3);
                crfwVar2.a = null;
                crfwVar2.b = null;
                crfwVar2.c = null;
                crfwVar2.d = null;
                crfwVar2.e = null;
                crfwVar2.i = 4;
                Object objA2 = fdin.a(fcyhVarA, crfvVar, crfwVar2);
                return objA2 != fcylVar ? fcylVar : objA2;
            }
            boolean z4 = crfwVar2.f;
            messageCoreData2 = (MessageCoreData) crfwVar2.e;
            aioz aiozVar4 = (aioz) crfwVar2.d;
            ekfw ekfwVar6 = (ekfw) crfwVar2.c;
            crap crapVar5 = (crap) crfwVar2.b;
            List list3 = (List) crfwVar2.a;
            fctl.b(objA);
            z = z4;
            list2 = list3;
            crapVar2 = crapVar5;
            aiozVar = aiozVar4;
            ekfwVar2 = ekfwVar6;
            ejlu ejluVar3 = (ejlu) objA;
            ekfwVar2.getClass();
            crfwVar2.a = crapVar2;
            crfwVar2.b = ekfwVar2;
            crfwVar2.c = aiozVar;
            crfwVar2.d = messageCoreData2;
            crfwVar2.e = ejluVar3;
            crfwVar2.f = z;
            crfwVar2.i = 3;
            MessageCoreData messageCoreData5 = messageCoreData2;
            objA = fdin.a(eicg.a(this.c), new crfn(null, this, list2, messageCoreData5, ekfwVar2), crfwVar2);
            if (objA != fcylVar) {
                ekfwVar3 = ekfwVar2;
                crapVar3 = crapVar2;
                ejluVar = ejluVar3;
                messageCoreData3 = messageCoreData5;
                aiozVar2 = aiozVar;
                z2 = z;
                fcyh fcyhVarA2 = eicg.a(this.y);
                crfv crfvVar2 = new crfv(null, this, ekfwVar3, aiozVar2, crapVar3, (ezda) objA, z2, ejluVar, messageCoreData3);
                crfwVar2.a = null;
                crfwVar2.b = null;
                crfwVar2.c = null;
                crfwVar2.d = null;
                crfwVar2.e = null;
                crfwVar2.i = 4;
                Object objA22 = fdin.a(fcyhVarA2, crfvVar2, crfwVar2);
                if (objA22 != fcylVar) {
                }
            }
        }
        MessageCoreData messageCoreData6 = (MessageCoreData) crfwVar2.e;
        aiozVarA = (aioz) crfwVar2.d;
        ekfwVar = (ekfw) crfwVar2.c;
        crapVar = (crap) crfwVar2.b;
        List list4 = (List) crfwVar2.a;
        fctl.b(objA);
        messageCoreData = messageCoreData6;
        list2 = list4;
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        crgq crgqVar = (crgq) this.k.b();
        crfwVar2.a = list2;
        crfwVar2.b = crapVar;
        crfwVar2.c = ekfwVar;
        crfwVar2.d = aiozVarA;
        crfwVar2.e = messageCoreData;
        crfwVar2.f = zBooleanValue;
        crfwVar2.i = 2;
        Object objA3 = crgqVar.a(crfwVar2);
        if (objA3 != fcylVar) {
            ekfw ekfwVar7 = ekfwVar;
            z = zBooleanValue;
            objA = objA3;
            ekfwVar2 = ekfwVar7;
            crap crapVar6 = crapVar;
            aiozVar = aiozVarA;
            messageCoreData2 = messageCoreData;
            crapVar2 = crapVar6;
            ejlu ejluVar32 = (ejlu) objA;
            ekfwVar2.getClass();
            crfwVar2.a = crapVar2;
            crfwVar2.b = ekfwVar2;
            crfwVar2.c = aiozVar;
            crfwVar2.d = messageCoreData2;
            crfwVar2.e = ejluVar32;
            crfwVar2.f = z;
            crfwVar2.i = 3;
            MessageCoreData messageCoreData52 = messageCoreData2;
            objA = fdin.a(eicg.a(this.c), new crfn(null, this, list2, messageCoreData52, ekfwVar2), crfwVar2);
            if (objA != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0036 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e6 A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:43:0x00de, B:45:0x00e6, B:46:0x00ea), top: B:60:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #2 {all -> 0x0107, blocks: (B:43:0x00de, B:45:0x00e6, B:46:0x00ea), top: B:60:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [crgd] */
    /* JADX WARN: Type inference failed for: r12v0, types: [ekfw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ekfw ekfwVar, fcxy fcxyVar) {
        crfy crfyVar;
        ekfw ekfwVar2;
        feav feavVar;
        aioz aiozVarA;
        fdkf fdkfVarE;
        ejkp ejkpVar;
        Object objC;
        feav feavVar2;
        aioz aiozVar;
        ekfw ekfwVar3;
        if (fcxyVar instanceof crfy) {
            crfyVar = (crfy) fcxyVar;
            int i = crfyVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                crfyVar.e = i - Integer.MIN_VALUE;
            } else {
                crfyVar = new crfy(this, fcxyVar);
            }
        }
        Object objH = crfyVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = crfyVar.e;
        try {
            if (i2 == 0) {
                fctl.b(objH);
                feav feavVar3 = this.s;
                crfyVar.a = ekfwVar;
                crfyVar.g = (feaz) feavVar3;
                crfyVar.e = 1;
                if (feavVar3.b(crfyVar) != fcylVar) {
                    ekfwVar2 = ekfwVar;
                    feavVar = feavVar3;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    ?? r12 = crfyVar.b;
                    aioz aiozVar2 = crfyVar.f;
                    feaz feazVar = crfyVar.g;
                    ekfw ekfwVar4 = (ekfw) crfyVar.a;
                    try {
                        fctl.b(objH);
                        aiozVarA = aiozVar2;
                        ekfwVar2 = ekfwVar4;
                        fdkfVarE = r12;
                        feavVar = feazVar;
                        crfyVar.a = ekfwVar2;
                        crfyVar.g = (feaz) feavVar;
                        crfyVar.f = aiozVarA;
                        crfyVar.b = null;
                        crfyVar.e = 3;
                        objC = fdkfVarE.c(crfyVar);
                        if (objC != fcylVar) {
                            ekfw ekfwVar5 = ekfwVar2;
                            feavVar2 = feavVar;
                            aiozVar = aiozVarA;
                            objH = objC;
                            ekfwVar3 = ekfwVar5;
                            final ejjv ejjvVar = (ejjv) objH;
                            if (m()) {
                            }
                        }
                        return fcylVar;
                    } catch (Throwable th) {
                        th = th;
                        ekfwVar = feazVar;
                        ekfwVar.d();
                        throw th;
                    }
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    feavVar = (feav) crfyVar.a;
                    fctl.b(objH);
                    ejkpVar = (ejkp) objH;
                    feavVar.d();
                    return ejkpVar;
                }
                aiozVar = crfyVar.f;
                feavVar2 = crfyVar.g;
                ekfwVar3 = (ekfw) crfyVar.a;
                try {
                    fctl.b(objH);
                    try {
                        final ejjv ejjvVar2 = (ejjv) objH;
                        if (m()) {
                            ejkpVar = this.p;
                            feavVar = feavVar2;
                            feavVar.d();
                            return ejkpVar;
                        }
                        aiozVar.getClass();
                        fdae fdaeVar = new fdae() { // from class: crfi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ejjv ejjvVar3 = ejjvVar2;
                                ejjvVar3.getClass();
                                return ejjvVar3;
                            }
                        };
                        crfyVar.a = feavVar2;
                        crfyVar.g = null;
                        crfyVar.f = null;
                        crfyVar.e = 4;
                        objH = h(ekfwVar3, aiozVar, fdaeVar, crfyVar);
                        if (objH != fcylVar) {
                            feavVar = feavVar2;
                            ejkpVar = (ejkp) objH;
                            feavVar.d();
                            return ejkpVar;
                        }
                        return fcylVar;
                    } catch (Throwable th2) {
                        th = th2;
                        ekfwVar = feavVar2;
                        ekfwVar.d();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ekfwVar = feavVar2;
                    ekfwVar.d();
                    throw th;
                }
            }
            feavVar = crfyVar.g;
            ekfwVar2 = (ekfw) crfyVar.a;
            fctl.b(objH);
            if (!m()) {
                ejkpVar = this.p;
                feavVar.d();
                return ejkpVar;
            }
            aiozVarA = ((aioy) this.g.b()).a();
            eiju eijuVarA = ((cree) this.u.b()).a();
            eijuVarA.getClass();
            fdkfVarE = auvw.e(eijuVarA);
            fdap fdapVar = this.H;
            crfyVar.a = ekfwVar2;
            crfyVar.g = (feaz) feavVar;
            crfyVar.f = aiozVarA;
            crfyVar.b = fdkfVarE;
            crfyVar.e = 2;
            if (fdapVar.invoke(crfyVar) != fcylVar) {
                crfyVar.a = ekfwVar2;
                crfyVar.g = (feaz) feavVar;
                crfyVar.f = aiozVarA;
                crfyVar.b = null;
                crfyVar.e = 3;
                objC = fdkfVarE.c(crfyVar);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0034 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:83:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [ekfw] */
    /* JADX WARN: Type inference failed for: r0v14, types: [ekfw] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [crfz, fcxy] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r10v0, types: [fdae] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r10v24, types: [ajfq] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [fcyl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [aioz] */
    /* JADX WARN: Type inference failed for: r1v7, types: [aioz] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ekfw ekfwVar, aioz aiozVar, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        ?? crfzVar;
        ajfq ajfqVar;
        ekfw ekfwVar2;
        Throwable th;
        Throwable th2;
        eieu eieuVar;
        crgd crgdVar;
        if (fcxyVar instanceof crfz) {
            crfz crfzVar2 = (crfz) fcxyVar;
            int i = crfzVar2.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crfzVar2.c = i - Integer.MIN_VALUE;
                crfzVar = crfzVar2;
            } else {
                crfzVar = new crfz(this, fcxyVar);
            }
        }
        Object obj = crfzVar.a;
        ?? r1 = fcyl.a;
        int i2 = crfzVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                try {
                    if (((Boolean) crfg.d.e()).booleanValue()) {
                        ajfqVar = new ajfq((ajfo) ((ajfp) this.C.b()).a.b(), new dzfh("SmartReplyLib configured diff"));
                        ajfqVar.a.H.b().b(ajfqVar.b);
                    } else {
                        ajfqVar = null;
                    }
                    try {
                        eieu eieuVarH = eiiy.h("SmartSuggestionRequesterImpl#createSmartReplyLib");
                        try {
                            if (!this.D) {
                                l();
                            }
                            if (this.E) {
                                if (ajfqVar != null) {
                                    ajfqVar.c = true;
                                    ajfqVar.a.H.b().a(ajfqVar.b);
                                }
                            } else if (((Boolean) ((cczi) tet.b.get()).e()).booleanValue()) {
                                Object objInvoke = fdaeVar.invoke();
                                crfzVar.d = ekfwVar;
                                crfzVar.e = aiozVar;
                                crfzVar.g = ajfqVar;
                                crfzVar.h = eieuVarH;
                                crfzVar.f = this;
                                crfzVar.c = 1;
                                Object objA = fdin.a(eicg.a(this.w), new crfr(null, this, (ejjv) objInvoke), crfzVar);
                                if (objA == r1) {
                                    return r1;
                                }
                                crfzVar = ekfwVar;
                                r1 = aiozVar;
                                eieuVar = eieuVarH;
                                crgdVar = this;
                                obj = objA;
                                fdaeVar = ajfqVar;
                            } else {
                                this.p = c((ejjv) fdaeVar.invoke(), new ekfw());
                            }
                            fczl.a(eieuVarH, null);
                            fdaa.a(ajfqVar, null);
                            ekfwVar.h(k(4, aiozVar.a()));
                            if (cqbe.d()) {
                                ((ajfo) this.A.b()).b(new dzfh("SmartReplyLib configured"));
                            }
                            return this.p;
                        } catch (Throwable th3) {
                            crfzVar = ekfwVar;
                            r1 = aiozVar;
                            th2 = th3;
                            eieuVar = eieuVarH;
                            fdaeVar = ajfqVar;
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        ekfwVar2 = ekfwVar;
                        th = th4;
                        try {
                            throw th;
                        } catch (Throwable th5) {
                            try {
                                fdaa.a(ajfqVar, th);
                                throw th5;
                            } catch (Throwable th6) {
                                th = th6;
                                ekfwVar = ekfwVar2;
                                ekfwVar.h(k(4, aiozVar.a()));
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    ekfwVar.h(k(4, aiozVar.a()));
                    throw th;
                }
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            crgdVar = crfzVar.f;
            eieuVar = crfzVar.h;
            fdaeVar = crfzVar.g;
            r1 = crfzVar.e;
            crfzVar = crfzVar.d;
            try {
                fctl.b(obj);
                crfzVar = crfzVar;
                r1 = r1;
                fdaeVar = fdaeVar;
            } catch (Throwable th8) {
                th2 = th8;
                try {
                    throw th2;
                } catch (Throwable th9) {
                    fczl.a(eieuVar, th2);
                    throw th9;
                }
            }
            crgdVar.p = (ejkp) obj;
            ejkp ejkpVar = this.p;
            fczl.a(eieuVar, null);
            try {
                fdaa.a(fdaeVar, null);
                crfzVar.h(k(4, r1.a()));
                return ejkpVar;
            } catch (Throwable th10) {
                th = th10;
                ekfwVar = crfzVar;
                aiozVar = r1;
                ekfwVar.h(k(4, aiozVar.a()));
                throw th;
            }
        } catch (Throwable th11) {
            th = th11;
            ajfqVar = fdaeVar;
            aiozVar = r1;
            ekfwVar2 = crfzVar;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqci
    public final void i(int i) {
        if (((Number) crfg.b.e()).intValue() > i) {
            return;
        }
        auvh.h(auvw.c(this.z, fcyi.a, fdjz.a, new crgc(this, null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(Throwable th) {
        if (((Boolean) ((cczi) crfg.e.get()).e()).booleanValue()) {
            auvh.h(((cden) this.j.b()).b(th));
        }
    }
}
