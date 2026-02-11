package defpackage;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.concurrent.ThreadLocalRandom;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajjo {
    public static final /* synthetic */ int d = 0;
    private final fcsu A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    private final cqbm F;
    private final fcsu G;
    public final awhr b;
    public final fcsu c;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final eygg i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final eygg m;
    private final fcsu n;
    private final eygg o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final eosc s;
    private final eosc t;
    private final eygg u;
    private final Context v;
    private final asrf w;
    private final eygg x;
    private final fcsu y;
    private final fcsu z;
    private static final cqce e = cqce.g("BugleUsageStatistics", "UsageStatsMessageEventBuilder");
    static final cczi a = cdag.c(cdag.b, "carrier_config_logging_sampling_percent", 1.0d);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajjo(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, eygg eyggVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, eygg eyggVar2, fcsu fcsuVar7, eygg eyggVar3, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, eosc eoscVar, eosc eoscVar2, eygg eyggVar4, asrf asrfVar, eygg eyggVar5, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, awhr awhrVar, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, cqbm cqbmVar, fcsu fcsuVar19) {
        this.v = context;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = eyggVar;
        this.j = fcsuVar4;
        this.k = fcsuVar5;
        this.l = fcsuVar6;
        this.m = eyggVar2;
        this.n = fcsuVar7;
        this.o = eyggVar3;
        this.p = fcsuVar8;
        this.q = fcsuVar9;
        this.r = fcsuVar10;
        this.s = eoscVar;
        this.t = eoscVar2;
        this.u = eyggVar4;
        this.w = asrfVar;
        this.x = eyggVar5;
        this.y = fcsuVar11;
        this.z = fcsuVar12;
        this.A = fcsuVar13;
        this.B = fcsuVar14;
        this.b = awhrVar;
        this.C = fcsuVar15;
        this.c = fcsuVar16;
        this.D = fcsuVar17;
        this.E = fcsuVar18;
        this.F = cqbmVar;
        this.G = fcsuVar19;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean m(int i, int i2) {
        return i >= 0 && i2 >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final int i) {
        fcsu fcsuVar = this.E;
        if (!((Optional) fcsuVar.b()).isPresent()) {
            return ((crkw) this.h.b()).b().h(new ejvr() { // from class: ajjn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    crku crkuVar = (crku) obj;
                    eltb eltbVarC = this.a.c(i);
                    boolean z = crkuVar.c;
                    eltbVarC.copyOnWrite();
                    eltf eltfVar = (eltf) eltbVarC.instance;
                    eltf eltfVar2 = eltf.a;
                    eltfVar.b |= 1073741824;
                    eltfVar.F = z;
                    boolean z2 = crkuVar.d;
                    eltbVarC.copyOnWrite();
                    eltf eltfVar3 = (eltf) eltbVarC.instance;
                    eltfVar3.b |= Integer.MIN_VALUE;
                    eltfVar3.G = z2;
                    if (tet.a()) {
                        boolean z3 = crkuVar.e;
                        eltbVarC.copyOnWrite();
                        eltf eltfVar4 = (eltf) eltbVarC.instance;
                        eltfVar4.c |= 1;
                        eltfVar4.H = z3;
                    }
                    return (eltf) eltbVarC.build();
                }
            }, this.s);
        }
        final eiju eijuVarB = ((crkw) this.h.b()).b();
        final eiju eijuVarB2 = ((cgte) ((Optional) fcsuVar.b()).get()).b();
        return eijx.m(eijuVarB, eijuVarB2).a(new Callable() { // from class: ajjm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                crku crkuVar = (crku) eork.q(eijuVarB);
                Boolean bool = (Boolean) eork.q(eijuVarB2);
                eltb eltbVarC = this.a.c(i);
                boolean z = crkuVar.c;
                eltbVarC.copyOnWrite();
                eltf eltfVar = (eltf) eltbVarC.instance;
                eltf eltfVar2 = eltf.a;
                eltfVar.b |= 1073741824;
                eltfVar.F = z;
                boolean z2 = crkuVar.d;
                eltbVarC.copyOnWrite();
                eltf eltfVar3 = (eltf) eltbVarC.instance;
                eltfVar3.b |= Integer.MIN_VALUE;
                eltfVar3.G = z2;
                boolean zBooleanValue = bool.booleanValue();
                eltbVarC.copyOnWrite();
                eltf eltfVar4 = (eltf) eltbVarC.instance;
                eltfVar4.c |= 512;
                eltfVar4.Q = zBooleanValue;
                if (tet.a()) {
                    boolean z3 = crkuVar.e;
                    eltbVarC.copyOnWrite();
                    eltf eltfVar5 = (eltf) eltbVarC.instance;
                    eltfVar5.c |= 1;
                    eltfVar5.H = z3;
                }
                return (eltf) eltbVarC.build();
            }
        }, this.s);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(MessageCoreData messageCoreData, final elof elofVar) {
        eiju eijuVarE = !messageCoreData.cS() ? eijx.e(messageCoreData.ah()) : ((baqm) this.C.b()).a(messageCoreData.A()).h(new ejvr() { // from class: ajji
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekgb ekgbVar = (ekgb) obj;
                return ekgbVar.size() != 1 ? Optional.empty() : Optional.of(((alrj) this.a.c.b()).q((ParticipantsTable.BindData) ekgbVar.get(0)));
            }
        }, this.t);
        eooz eoozVar = new eooz() { // from class: ajjg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final awhr awhrVar = this.a.b;
                awhrVar.getClass();
                return (ListenableFuture) ((Optional) obj).map(new Function() { // from class: ajjj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return awhrVar.c((alqm) obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(eijx.e(awhp.e()));
            }
        };
        eosc eoscVar = this.t;
        return eijuVarE.i(eoozVar, eoscVar).h(new ejvr() { // from class: ajjh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                int i = ajjo.d;
                enyw enywVar = ((awhp) obj).f(cefn.TACHYGRAM.name()) ? enyw.RCS_TACHYGRAM : enyw.UNKNOWN_RCS_TYPE;
                elof elofVar2 = elofVar;
                elofVar2.copyOnWrite();
                elpg elpgVar = (elpg) elofVar2.instance;
                evsy evsyVar = elpg.a;
                elpgVar.Z = enywVar.h;
                elpgVar.d |= 4194304;
                return null;
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0443  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eltb c(int i) {
        int i2;
        eltb eltbVar = (eltb) eltf.a.createBuilder();
        fcsu fcsuVar = this.k;
        boolean zD = ((crma) fcsuVar.b()).d();
        eltbVar.copyOnWrite();
        eltf eltfVar = (eltf) eltbVar.instance;
        int i3 = 1;
        eltfVar.b |= 1;
        eltfVar.d = zD;
        boolean zI = ((crma) fcsuVar.b()).i();
        eltbVar.copyOnWrite();
        eltf eltfVar2 = (eltf) eltbVar.instance;
        eltfVar2.b |= 4;
        eltfVar2.f = zI;
        boolean zN = ((crma) fcsuVar.b()).n();
        eltbVar.copyOnWrite();
        eltf eltfVar3 = (eltf) eltbVar.instance;
        eltfVar3.b |= 8;
        eltfVar3.g = zN;
        boolean zH = ((crma) fcsuVar.b()).h();
        eltbVar.copyOnWrite();
        eltf eltfVar4 = (eltf) eltbVar.instance;
        eltfVar4.b |= 2;
        eltfVar4.e = zH;
        boolean zK = ((crma) fcsuVar.b()).k();
        eltbVar.copyOnWrite();
        eltf eltfVar5 = (eltf) eltbVar.instance;
        eltfVar5.b |= 16;
        eltfVar5.h = zK;
        boolean zQ = ((crma) fcsuVar.b()).q();
        eltbVar.copyOnWrite();
        eltf eltfVar6 = (eltf) eltbVar.instance;
        eltfVar6.b |= 64;
        eltfVar6.j = zQ;
        boolean zP = ((crma) fcsuVar.b()).p();
        eltbVar.copyOnWrite();
        eltf eltfVar7 = (eltf) eltbVar.instance;
        eltfVar7.b |= 32;
        eltfVar7.i = zP;
        fcsu fcsuVar2 = this.g;
        boolean zN2 = ((crqx) fcsuVar2.b()).n();
        eltbVar.copyOnWrite();
        eltf eltfVar8 = (eltf) eltbVar.instance;
        eltfVar8.b |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
        eltfVar8.C = zN2;
        boolean zM = ((crqx) fcsuVar2.b()).m();
        eltbVar.copyOnWrite();
        eltf eltfVar9 = (eltf) eltbVar.instance;
        eltfVar9.b |= VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS;
        eltfVar9.D = zM;
        crqx crqxVar = (crqx) fcsuVar2.b();
        crqv crqvVar = crqxVar.a;
        Resources resources = crqxVar.b;
        boolean zQ2 = crqvVar.q(resources.getString(R.string.p2p_conversation_suggestions_training_enabled_pref_key), resources.getBoolean(R.bool.p2p_conversation_suggestions_training_enabled_pref_default));
        eltbVar.copyOnWrite();
        eltf eltfVar10 = (eltf) eltbVar.instance;
        eltfVar10.b |= 131072;
        eltfVar10.u = zQ2;
        boolean zG = ((crqx) fcsuVar2.b()).g();
        eltbVar.copyOnWrite();
        eltf eltfVar11 = (eltf) eltbVar.instance;
        eltfVar11.b |= VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
        eltfVar11.B = zG;
        boolean zO = ((crqx) fcsuVar2.b()).o();
        eltbVar.copyOnWrite();
        eltf eltfVar12 = (eltf) eltbVar.instance;
        eltfVar12.b |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
        eltfVar12.E = zO;
        boolean zF = ((crqx) fcsuVar2.b()).f();
        eltbVar.copyOnWrite();
        eltf eltfVar13 = (eltf) eltbVar.instance;
        eltfVar13.b |= 256;
        eltfVar13.l = zF;
        boolean zH2 = ((crqx) fcsuVar2.b()).h();
        eltbVar.copyOnWrite();
        eltf eltfVar14 = (eltf) eltbVar.instance;
        eltfVar14.b |= 262144;
        eltfVar14.v = zH2;
        boolean zK2 = ((crqx) fcsuVar2.b()).k();
        eltbVar.copyOnWrite();
        eltf eltfVar15 = (eltf) eltbVar.instance;
        eltfVar15.b |= 524288;
        eltfVar15.w = zK2;
        int i4 = ((crqx) fcsuVar2.b()).c.a("spam_protection_feature_consent").b;
        if (i4 == 0) {
            i2 = 1;
        } else if (i4 == 1) {
            i2 = 2;
        } else if (i4 == 2) {
            i2 = 3;
        } else if (i4 == 3) {
            i2 = 4;
        } else {
            if (i4 != 4) {
                throw new IllegalStateException(a.g(i4, "Unknown consent state. Current state is: "));
            }
            i2 = 5;
        }
        eltbVar.copyOnWrite();
        eltf eltfVar16 = (eltf) eltbVar.instance;
        eltfVar16.O = i2 - 1;
        eltfVar16.c |= 128;
        String strA = ((crpp) this.u.b()).a();
        eltbVar.copyOnWrite();
        eltf eltfVar17 = (eltf) eltbVar.instance;
        strA.getClass();
        eltfVar17.b |= 128;
        eltfVar17.k = strA;
        crqx crqxVar2 = (crqx) fcsuVar2.b();
        crqv crqvVar2 = crqxVar2.a;
        Resources resources2 = crqxVar2.b;
        boolean zQ3 = crqvVar2.q(resources2.getString(R.string.send_sound_pref_key), resources2.getBoolean(R.bool.send_sound_pref_default));
        eltbVar.copyOnWrite();
        eltf eltfVar18 = (eltf) eltbVar.instance;
        eltfVar18.b |= 65536;
        eltfVar18.t = zQ3;
        boolean zG2 = ((cpch) this.l.b()).g();
        eltbVar.copyOnWrite();
        eltf eltfVar19 = (eltf) eltbVar.instance;
        eltfVar19.b |= 16384;
        eltfVar19.r = zG2;
        eygg eyggVar = this.m;
        boolean zC = ((cmuq) eyggVar.b()).c(i);
        eltbVar.copyOnWrite();
        eltf eltfVar20 = (eltf) eltbVar.instance;
        eltfVar20.b |= 512;
        eltfVar20.m = zC;
        boolean zD2 = ((cmuq) eyggVar.b()).d(i);
        eltbVar.copyOnWrite();
        eltf eltfVar21 = (eltf) eltbVar.instance;
        eltfVar21.b |= 32768;
        eltfVar21.s = zD2;
        cmuq cmuqVar = (cmuq) eyggVar.b();
        boolean zQ4 = i == Integer.MIN_VALUE ? false : cmuqVar.f.a(i).q(cmuqVar.c.getResources().getString(R.string.auto_retrieve_mms_when_roaming_pref_key), cmuqVar.d.a(i).o());
        eltbVar.copyOnWrite();
        eltf eltfVar22 = (eltf) eltbVar.instance;
        eltfVar22.b |= 1024;
        eltfVar22.n = zQ4;
        boolean zE = ((cmuq) eyggVar.b()).e(i);
        eltbVar.copyOnWrite();
        eltf eltfVar23 = (eltf) eltbVar.instance;
        eltfVar23.b |= 4194304;
        eltfVar23.y = zE;
        boolean zC2 = ((cmwd) this.n.b()).c(i);
        eltbVar.copyOnWrite();
        eltf eltfVar24 = (eltf) eltbVar.instance;
        eltfVar24.b |= 1048576;
        eltfVar24.x = zC2;
        boolean zO2 = ((cjzq) this.B.b()).o();
        eltbVar.copyOnWrite();
        eltf eltfVar25 = (eltf) eltbVar.instance;
        eltfVar25.b |= 2048;
        eltfVar25.o = zO2;
        crqx crqxVar3 = (crqx) fcsuVar2.b();
        crqv crqvVar3 = crqxVar3.a;
        Resources resources3 = crqxVar3.b;
        boolean zQ5 = crqvVar3.q(resources3.getString(R.string.send_seen_report_rcs_pref_key), resources3.getBoolean(R.bool.send_seen_report_rcs_pref_default));
        eltbVar.copyOnWrite();
        eltf eltfVar26 = (eltf) eltbVar.instance;
        eltfVar26.b |= 4096;
        eltfVar26.p = zQ5;
        boolean zL = ((crqx) fcsuVar2.b()).l();
        eltbVar.copyOnWrite();
        eltf eltfVar27 = (eltf) eltbVar.instance;
        eltfVar27.b |= 8192;
        eltfVar27.q = zL;
        int iOrdinal = ((chwq) this.j.b()).h().ordinal();
        int i5 = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? 1 : 2 : 3 : 4 : 5;
        eltbVar.copyOnWrite();
        eltf eltfVar28 = (eltf) eltbVar.instance;
        eltfVar28.z = i5 - 1;
        eltfVar28.b |= VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        float fD = ((cqmp) this.o.b()).d(this.v);
        eltbVar.copyOnWrite();
        eltf eltfVar29 = (eltf) eltbVar.instance;
        eltfVar29.b |= 16777216;
        eltfVar29.A = fD;
        boolean zJ = ((cgbn) this.q.b()).J();
        eltbVar.copyOnWrite();
        eltf eltfVar30 = (eltf) eltbVar.instance;
        eltfVar30.c |= 8;
        eltfVar30.K = zJ;
        fcsu fcsuVar3 = this.y;
        NotificationChannel notificationChannelA = ((cgoq) fcsuVar3.b()).a();
        boolean zShouldVibrate = notificationChannelA.shouldVibrate();
        eltbVar.copyOnWrite();
        eltf eltfVar31 = (eltf) eltbVar.instance;
        eltfVar31.c |= 2;
        eltfVar31.I = zShouldVibrate;
        boolean zCanShowBadge = notificationChannelA.canShowBadge();
        eltbVar.copyOnWrite();
        eltf eltfVar32 = (eltf) eltbVar.instance;
        eltfVar32.c |= 64;
        eltfVar32.N = zCanShowBadge;
        boolean zCanBypassDnd = notificationChannelA.canBypassDnd();
        eltbVar.copyOnWrite();
        eltf eltfVar33 = (eltf) eltbVar.instance;
        eltfVar33.c |= 4;
        eltfVar33.J = zCanBypassDnd;
        int importance = ((cgoq) fcsuVar3.b()).a().getImportance();
        int i6 = importance != 1 ? importance != 2 ? importance != 3 ? importance != 4 ? 1 : 2 : 3 : 4 : 5;
        eltbVar.copyOnWrite();
        eltf eltfVar34 = (eltf) eltbVar.instance;
        eltfVar34.L = i6 - 1;
        eltfVar34.c |= 16;
        int lockscreenVisibility = ((cgoq) fcsuVar3.b()).a().getLockscreenVisibility();
        if (lockscreenVisibility == -1000) {
            i3 = 2;
        } else if (lockscreenVisibility == -1) {
            i3 = 4;
        } else if (lockscreenVisibility == 0) {
            i3 = 3;
        } else if (lockscreenVisibility == 1) {
        }
        eltbVar.copyOnWrite();
        eltf eltfVar35 = (eltf) eltbVar.instance;
        eltfVar35.M = i3 - 1;
        eltfVar35.c |= 32;
        boolean zBooleanValue = ((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue();
        eltbVar.copyOnWrite();
        eltf eltfVar36 = (eltf) eltbVar.instance;
        eltfVar36.c |= 256;
        eltfVar36.P = zBooleanValue;
        return eltbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional d() {
        if (((Optional) this.i.b()).isPresent()) {
            return Optional.empty();
        }
        try {
            return Optional.of(this.v.getPackageManager().getPackageInfo("com.google.android.ims", 0));
        } catch (PackageManager.NameNotFoundException unused) {
            return Optional.empty();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        return (String) d().map(new Function() { // from class: ajjl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i = ajjo.d;
                return ((PackageInfo) obj).versionName;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse("NOT_AVAILABLE");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(elof elofVar, int i) {
        Optional optionalOf;
        boolean z;
        eltg eltgVar = (eltg) eltk.a.createBuilder();
        eltgVar.copyOnWrite();
        eltk eltkVar = (eltk) eltgVar.instance;
        eltkVar.b |= 1;
        eltkVar.c = i;
        eltk eltkVar2 = (eltk) eltgVar.build();
        Optional optionalI = ((cmlb) this.A.b()).i(i);
        if (optionalI.isEmpty()) {
            cqbd cqbdVarA = e.a();
            cqbdVarA.I("No subscription found for subId");
            cqbdVarA.y("subId", i);
            cqbdVarA.r();
            optionalOf = Optional.empty();
        } else {
            optionalOf = Optional.of(((cmmh) optionalI.get()).p);
        }
        eltg eltgVar2 = (eltg) eltkVar2.toBuilder();
        enwr enwrVar = ((dggw) this.D.b()).c(i).a;
        eltgVar2.copyOnWrite();
        eltk eltkVar3 = (eltk) eltgVar2.instance;
        eltkVar3.j = enwrVar.N;
        eltkVar3.b |= 64;
        eltk eltkVar4 = (eltk) eltgVar2.build();
        if (optionalOf.isPresent()) {
            eltg eltgVar3 = (eltg) eltkVar4.toBuilder();
            Object obj = optionalOf.get();
            eltgVar3.copyOnWrite();
            eltk eltkVar5 = (eltk) eltgVar3.instance;
            eltkVar5.b |= 32;
            eltkVar5.i = (String) obj;
            eltkVar4 = (eltk) eltgVar3.build();
        }
        eltg eltgVar4 = (eltg) eltkVar4.toBuilder();
        eltj eltjVar = eltkVar4.f;
        if (eltjVar == null) {
            eltjVar = eltj.a;
        }
        elti eltiVar = (elti) eltjVar.toBuilder();
        fcsu fcsuVar = this.f;
        int iD = ((crny) fcsuVar.b()).d();
        fcsu fcsuVar2 = this.p;
        if (!((aqsj) fcsuVar2.b()).a()) {
            boolean z2 = i == iD;
            eltiVar.copyOnWrite();
            eltj eltjVar2 = (eltj) eltiVar.instance;
            eltjVar2.b |= 1;
            eltjVar2.c = z2;
        } else if (m(i, iD)) {
            boolean z3 = i == iD;
            eltiVar.copyOnWrite();
            eltj eltjVar3 = (eltj) eltiVar.instance;
            eltjVar3.b |= 1;
            eltjVar3.c = z3;
        }
        int iC = ((crny) fcsuVar.b()).c();
        if (!((aqsj) fcsuVar2.b()).a()) {
            boolean z4 = i == iC;
            eltiVar.copyOnWrite();
            eltj eltjVar4 = (eltj) eltiVar.instance;
            eltjVar4.b |= 2;
            eltjVar4.d = z4;
        } else if (m(i, iC)) {
            boolean z5 = i == iC;
            eltiVar.copyOnWrite();
            eltj eltjVar5 = (eltj) eltiVar.instance;
            eltjVar5.b |= 2;
            eltjVar5.d = z5;
        }
        int iB = ((crny) fcsuVar.b()).b();
        if (!((aqsj) fcsuVar2.b()).a()) {
            boolean z6 = i == iB;
            eltiVar.copyOnWrite();
            eltj eltjVar6 = (eltj) eltiVar.instance;
            eltjVar6.b |= 4;
            eltjVar6.e = z6;
        } else if (m(i, iB)) {
            boolean z7 = i == iB;
            eltiVar.copyOnWrite();
            eltj eltjVar7 = (eltj) eltiVar.instance;
            eltjVar7.b |= 4;
            eltjVar7.e = z7;
        }
        int iF = ((crny) fcsuVar.b()).f();
        if (!((aqsj) fcsuVar2.b()).a()) {
            z = i == iF;
            eltiVar.copyOnWrite();
            eltj eltjVar8 = (eltj) eltiVar.instance;
            eltjVar8.b |= 8;
            eltjVar8.f = z;
        } else if (m(i, iF)) {
            z = i == iF;
            eltiVar.copyOnWrite();
            eltj eltjVar9 = (eltj) eltiVar.instance;
            eltjVar9.b |= 8;
            eltjVar9.f = z;
        }
        eltj eltjVar10 = (eltj) eltiVar.build();
        eltgVar4.copyOnWrite();
        eltk eltkVar6 = (eltk) eltgVar4.instance;
        eltjVar10.getClass();
        eltkVar6.f = eltjVar10;
        eltkVar6.b |= 8;
        eltk eltkVar7 = (eltk) eltgVar4.build();
        elofVar.copyOnWrite();
        elpg elpgVar = (elpg) elofVar.instance;
        evsy evsyVar = elpg.a;
        eltkVar7.getClass();
        elpgVar.m = eltkVar7;
        elpgVar.c |= 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(elof elofVar) {
        int iY = ((cqey) this.F.a()).y();
        elofVar.copyOnWrite();
        elpg elpgVar = (elpg) elofVar.instance;
        evsy evsyVar = elpg.a;
        elpgVar.aA = iY - 1;
        elpgVar.e |= 262144;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(MessageCoreData messageCoreData, elof elofVar) {
        if (messageCoreData.cX()) {
            int I = ((chwq) this.j.b()).I();
            elofVar.copyOnWrite();
            elpg elpgVar = (elpg) elofVar.instance;
            evsy evsyVar = elpg.a;
            elpgVar.ac = I - 1;
            elpgVar.d |= VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(MessageCoreData messageCoreData, elof elofVar) {
        elpg elpgVar = (elpg) elofVar.instance;
        if ((elpgVar.d & 2097152) != 0) {
            enyw enywVarB = enyw.b(elpgVar.Y);
            if (enywVarB == null) {
                enywVarB = enyw.UNKNOWN_RCS_TYPE;
            }
            if (enywVarB != enyw.UNKNOWN_RCS_TYPE) {
                return;
            }
        }
        if (messageCoreData == null || messageCoreData.cX()) {
            enyw enywVarA = this.w.a();
            elofVar.copyOnWrite();
            elpg elpgVar2 = (elpg) elofVar.instance;
            elpgVar2.Y = enywVarA.h;
            elpgVar2.d |= 2097152;
            return;
        }
        enyw enywVar = enyw.NOT_RCS;
        elofVar.copyOnWrite();
        elpg elpgVar3 = (elpg) elofVar.instance;
        elpgVar3.Y = enywVar.h;
        elpgVar3.d |= 2097152;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(MessageCoreData messageCoreData, final elof elofVar, Optional optional) {
        optional.ifPresent(new Consumer() { // from class: ajjk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                elof elofVar2 = elofVar;
                elofVar2.copyOnWrite();
                elpg elpgVar = (elpg) elofVar2.instance;
                evsy evsyVar = elpg.a;
                elpgVar.Y = ((enyw) obj).h;
                elpgVar.d |= 2097152;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        i(messageCoreData, elofVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final elpl k(List list, int i) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MessagePartCoreData messagePartCoreData = (MessagePartCoreData) it.next();
            elhd elhdVar = (elhd) elhe.a.createBuilder();
            String strR = messagePartCoreData.R();
            if (strR == null) {
                elhc elhcVar = elhc.UNKNOWN_BUGLE_CONTENT_TYPE;
                elhdVar.copyOnWrite();
                elhe elheVar = (elhe) elhdVar.instance;
                elheVar.c = elhcVar.a();
                elheVar.b |= 1;
            } else {
                elhc elhcVarA = cqmg.a(strR);
                elhdVar.copyOnWrite();
                elhe elheVar2 = (elhe) elhdVar.instance;
                elheVar2.c = elhcVarA.a();
                elheVar2.b |= 1;
                if (((aqzu) this.G.b()).a() && elhcVarA == elhc.UNKNOWN_BUGLE_CONTENT_TYPE) {
                    elhdVar.copyOnWrite();
                    elhe elheVar3 = (elhe) elhdVar.instance;
                    elheVar3.b |= 64;
                    elheVar3.h = strR;
                }
            }
            elha elhaVarK = messagePartCoreData.K();
            elhdVar.copyOnWrite();
            elhe elheVar4 = (elhe) elhdVar.instance;
            elheVar4.d = elhaVarK.a();
            int i2 = 4;
            elheVar4.b |= 4;
            elhdVar.copyOnWrite();
            elhe.a((elhe) elhdVar.instance);
            int i3 = 13;
            if (i != 13) {
                i3 = i;
            } else if (((Boolean) ((cczi) ajhd.e.get()).e()).booleanValue()) {
                long jBJ = messagePartCoreData.bJ();
                elhdVar.copyOnWrite();
                elhe elheVar5 = (elhe) elhdVar.instance;
                elheVar5.b |= 32;
                elheVar5.g = jBJ;
            }
            if (messagePartCoreData.bg()) {
                elgt elgtVar = (elgt) elgu.a.createBuilder();
                int i4 = true != messagePartCoreData.aW() ? 3 : 4;
                elgtVar.copyOnWrite();
                elgu elguVar = (elgu) elgtVar.instance;
                elguVar.c = elhs.a(i4);
                elguVar.b |= 1;
                int i5 = messagePartCoreData.p() >= 0 ? 4 : 3;
                elgtVar.copyOnWrite();
                elgu elguVar2 = (elgu) elgtVar.instance;
                elguVar2.d = elhs.a(i5);
                elguVar2.b |= 2;
                elgu elguVar3 = (elgu) elgtVar.build();
                elhdVar.copyOnWrite();
                elhe elheVar6 = (elhe) elhdVar.instance;
                elguVar3.getClass();
                elheVar6.e = elguVar3;
                elheVar6.b |= 8;
                int iA = cqmf.a(messagePartCoreData.p());
                elhdVar.copyOnWrite();
                elhe elheVar7 = (elhe) elhdVar.instance;
                elheVar7.f = elgz.a(iA);
                elheVar7.b |= 16;
            } else {
                elgt elgtVar2 = (elgt) elgu.a.createBuilder();
                elgtVar2.copyOnWrite();
                elgu elguVar4 = (elgu) elgtVar2.instance;
                elguVar4.c = elhs.a(2);
                elguVar4.b |= 1;
                elgtVar2.copyOnWrite();
                elgu elguVar5 = (elgu) elgtVar2.instance;
                elguVar5.d = elhs.a(2);
                elguVar5.b |= 2;
                elgu elguVar6 = (elgu) elgtVar2.build();
                elhdVar.copyOnWrite();
                elhe elheVar8 = (elhe) elhdVar.instance;
                elguVar6.getClass();
                elheVar8.e = elguVar6;
                elheVar8.b |= 8;
            }
            if (i3 == 2 || i3 == 6) {
                elha elhaVarK2 = messagePartCoreData.K();
                fcsu fcsuVar = this.z;
                if (((ajhd) fcsuVar.b()).Y()) {
                    int iOrdinal = elhaVarK2.ordinal();
                    if (iOrdinal == 34) {
                        i2 = 9;
                    } else if (iOrdinal != 46 && iOrdinal != 42 && iOrdinal != 43) {
                        switch (iOrdinal) {
                            case 3:
                            case 4:
                            case 5:
                                break;
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                                i2 = 6;
                                break;
                            case 10:
                                i2 = 5;
                                break;
                            default:
                                switch (iOrdinal) {
                                    case 26:
                                    case 27:
                                    case 28:
                                        break;
                                    default:
                                        i2 = 1;
                                        break;
                                }
                            case 11:
                                i2 = 8;
                                break;
                        }
                    }
                    if (i2 != 1) {
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        elmy elmyVar = (elmy) elmz.a.createBuilder();
                        elmyVar.copyOnWrite();
                        elmz elmzVar = (elmz) elmyVar.instance;
                        elmzVar.c = 3;
                        elmzVar.b = 1 | elmzVar.b;
                        elmyVar.copyOnWrite();
                        elmz elmzVar2 = (elmz) elmyVar.instance;
                        elmzVar2.d = i2 - 1;
                        elmzVar2.b |= 2;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        elmz elmzVar3 = (elmz) elmyVar.build();
                        elmzVar3.getClass();
                        ellhVar.u = elmzVar3;
                        ellhVar.b |= 8192;
                        ((aill) this.r.b()).j(ellgVar);
                    }
                } else {
                    ((ajhd) fcsuVar.b()).n();
                }
            }
            arrayList.add((elhe) elhdVar.build());
        }
        elpk elpkVar = (elpk) elpl.a.createBuilder();
        elpkVar.copyOnWrite();
        elpl elplVar = (elpl) elpkVar.instance;
        elplVar.a();
        evpz.addAll(arrayList, elplVar.b);
        return (elpl) elpkVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(elof elofVar, int i, int i2, int i3) {
        int i4;
        int i5;
        elvp elvpVar;
        int i6 = i;
        if (!((crma) this.k.b()).k()) {
            e.r("Not logging carrier config values because phone permissions are missing");
            return;
        }
        int i7 = cmtl.l;
        if (i6 == 2) {
            i4 = i2 - 1;
            if (i4 == 1) {
                i5 = i6 != 2 ? 1 : 2;
            } else if (i4 != 2) {
                i5 = 5;
                if (i4 != 3) {
                    if (i4 != 5) {
                        if (i4 != 6) {
                            if (i4 != 12) {
                                if (i4 != 14) {
                                    if (i4 == 15) {
                                        i5 = i6 == 2 ? 3 : 4;
                                    }
                                }
                                i5 = 6;
                            }
                        }
                    }
                    if (i6 != 2) {
                    }
                } else if (i6 != 3) {
                    i5 = 6;
                }
            }
        } else {
            if (i6 == 3) {
                i6 = 3;
                i4 = i2 - 1;
                if (i4 == 1) {
                }
            }
            i5 = 6;
        }
        if (i5 != 6 && ccze.a(ThreadLocalRandom.current(), a)) {
            cmtl cmtlVar = (cmtl) this.x.b();
            if (cmtlVar.a != null) {
                cmtlVar.g.putAll(cmtlVar.d.a(i3));
                cmtlVar.h.putAll(cmtlVar.c.a(i3));
                cmtlVar.i = cmtlVar.e.a(i3);
                cmtlVar.j = cmtlVar.b.b(i3);
                cmtlVar.k = cmtlVar.f.a(i3);
            }
            int i8 = i5 - 1;
            if (i8 == 0) {
                elvo elvoVar = (elvo) elvp.a.createBuilder();
                elhv elhvVarA = cmtlVar.a("enabledMMS");
                elvoVar.copyOnWrite();
                elvp elvpVar2 = (elvp) elvoVar.instance;
                elhvVarA.getClass();
                elvpVar2.d = elhvVarA;
                elvpVar2.b |= 1;
                elhv elhvVarA2 = cmtlVar.a("enableGroupMms");
                elvoVar.copyOnWrite();
                elvp elvpVar3 = (elvp) elvoVar.instance;
                elhvVarA2.getClass();
                elvpVar3.e = elhvVarA2;
                elvpVar3.b |= 2;
                elhv elhvVarA3 = cmtlVar.a("groupChatDefaultsToMMS");
                elvoVar.copyOnWrite();
                elvp elvpVar4 = (elvp) elvoVar.instance;
                elhvVarA3.getClass();
                elvpVar4.f = elhvVarA3;
                elvpVar4.b |= 4;
                embi embiVarB = cmtlVar.b("recipientLimit");
                elvoVar.copyOnWrite();
                elvp elvpVar5 = (elvp) elvoVar.instance;
                embiVarB.getClass();
                elvpVar5.o = embiVarB;
                elvpVar5.b |= 4096;
                emit emitVarC = cmtlVar.c("spamForwardingNumber");
                elvoVar.copyOnWrite();
                elvp elvpVar6 = (elvp) elvoVar.instance;
                emitVarC.getClass();
                elvpVar6.s = emitVarC;
                elvpVar6.b |= 65536;
                elhv elhvVarA4 = cmtlVar.a("allowEditingSmscAddress");
                elvoVar.copyOnWrite();
                elvp elvpVar7 = (elvp) elvoVar.instance;
                elhvVarA4.getClass();
                elvpVar7.N = elhvVarA4;
                elvpVar7.c |= 32;
                elhv elhvVarA5 = cmtlVar.a("aliasEnabled");
                elvoVar.copyOnWrite();
                elvp elvpVar8 = (elvp) elvoVar.instance;
                elhvVarA5.getClass();
                elvpVar8.t = elhvVarA5;
                elvpVar8.b |= 131072;
                embi embiVarB2 = cmtlVar.b("aliasMinChars");
                elvoVar.copyOnWrite();
                elvp elvpVar9 = (elvp) elvoVar.instance;
                embiVarB2.getClass();
                elvpVar9.u = embiVarB2;
                elvpVar9.b |= 262144;
                embi embiVarB3 = cmtlVar.b("aliasMaxChars");
                elvoVar.copyOnWrite();
                elvp elvpVar10 = (elvp) elvoVar.instance;
                embiVarB3.getClass();
                elvpVar10.v = embiVarB3;
                elvpVar10.b |= 524288;
                elhv elhvVarA6 = cmtlVar.a("enableMultipartSMS");
                elvoVar.copyOnWrite();
                elvp elvpVar11 = (elvp) elvoVar.instance;
                elhvVarA6.getClass();
                elvpVar11.w = elhvVarA6;
                elvpVar11.b |= 1048576;
                elhv elhvVarA7 = cmtlVar.a("sendMultipartSmsAsSeparateMessages");
                elvoVar.copyOnWrite();
                elvp elvpVar12 = (elvp) elvoVar.instance;
                elhvVarA7.getClass();
                elvpVar12.x = elhvVarA7;
                elvpVar12.b |= 2097152;
                elhv elhvVarA8 = cmtlVar.a("smsUsesSimpleCharactersOnly");
                elvoVar.copyOnWrite();
                elvp elvpVar13 = (elvp) elvoVar.instance;
                elhvVarA8.getClass();
                elvpVar13.y = elhvVarA8;
                elvpVar13.b |= 4194304;
                elhv elhvVarA9 = cmtlVar.a("smsEncodingChangeable");
                elvoVar.copyOnWrite();
                elvp elvpVar14 = (elvp) elvoVar.instance;
                elhvVarA9.getClass();
                elvpVar14.z = elhvVarA9;
                elvpVar14.b |= VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                embi embiVarB4 = cmtlVar.b("smsToMmsTextThreshold");
                elvoVar.copyOnWrite();
                elvp elvpVar15 = (elvp) elvoVar.instance;
                embiVarB4.getClass();
                elvpVar15.B = embiVarB4;
                elvpVar15.b |= VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
                embi embiVarB5 = cmtlVar.b("smsToMmsTextLengthThreshold");
                elvoVar.copyOnWrite();
                elvp elvpVar16 = (elvp) elvoVar.instance;
                embiVarB5.getClass();
                elvpVar16.C = embiVarB5;
                elvpVar16.b |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
                embi embiVarB6 = cmtlVar.b("maxMessageTextSize");
                elvoVar.copyOnWrite();
                elvp elvpVar17 = (elvp) elvoVar.instance;
                embiVarB6.getClass();
                elvpVar17.D = embiVarB6;
                elvpVar17.b |= VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS;
                embi embiVarB7 = cmtlVar.b("emailGatewaySmsToMmsTextThreshold");
                elvoVar.copyOnWrite();
                elvp elvpVar18 = (elvp) elvoVar.instance;
                embiVarB7.getClass();
                elvpVar18.F = embiVarB7;
                elvpVar18.b |= 536870912;
                emit emitVarC2 = cmtlVar.c("emailGatewayNumber");
                elvoVar.copyOnWrite();
                elvp elvpVar19 = (elvp) elvoVar.instance;
                emitVarC2.getClass();
                elvpVar19.G = emitVarC2;
                elvpVar19.b |= 1073741824;
                elvpVar = (elvp) elvoVar.build();
            } else if (i8 == 1) {
                elvo elvoVar2 = (elvo) elvp.a.createBuilder();
                elhv elhvVarA10 = cmtlVar.a("enabledMMS");
                elvoVar2.copyOnWrite();
                elvp elvpVar20 = (elvp) elvoVar2.instance;
                elhvVarA10.getClass();
                elvpVar20.d = elhvVarA10;
                elvpVar20.b |= 1;
                elhv elhvVarA11 = cmtlVar.a("enableGroupMms");
                elvoVar2.copyOnWrite();
                elvp elvpVar21 = (elvp) elvoVar2.instance;
                elhvVarA11.getClass();
                elvpVar21.e = elhvVarA11;
                elvpVar21.b |= 2;
                elhv elhvVarA12 = cmtlVar.a("groupChatDefaultsToMMS");
                elvoVar2.copyOnWrite();
                elvp elvpVar22 = (elvp) elvoVar2.instance;
                elhvVarA12.getClass();
                elvpVar22.f = elhvVarA12;
                elvpVar22.b |= 4;
                elhv elhvVarA13 = cmtlVar.a("supportMmsContentDisposition");
                elvoVar2.copyOnWrite();
                elvp elvpVar23 = (elvp) elvoVar2.instance;
                elhvVarA13.getClass();
                elvpVar23.g = elhvVarA13;
                elvpVar23.b |= 8;
                elhv elhvVarA14 = cmtlVar.a("supportHttpCharsetHeader");
                elvoVar2.copyOnWrite();
                elvp elvpVar24 = (elvp) elvoVar2.instance;
                elhvVarA14.getClass();
                elvpVar24.h = elhvVarA14;
                elvpVar24.b |= 16;
                embi embiVarB8 = cmtlVar.b("httpSocketTimeout");
                elvoVar2.copyOnWrite();
                elvp elvpVar25 = (elvp) elvoVar2.instance;
                embiVarB8.getClass();
                elvpVar25.i = embiVarB8;
                elvpVar25.b |= 32;
                embi embiVarB9 = cmtlVar.b("maxImageHeight");
                elvoVar2.copyOnWrite();
                elvp elvpVar26 = (elvp) elvoVar2.instance;
                embiVarB9.getClass();
                elvpVar26.j = embiVarB9;
                elvpVar26.b |= 64;
                embi embiVarB10 = cmtlVar.b("maxImageWidth");
                elvoVar2.copyOnWrite();
                elvp elvpVar27 = (elvp) elvoVar2.instance;
                embiVarB10.getClass();
                elvpVar27.k = embiVarB10;
                elvpVar27.b |= 128;
                elhv elhvVarA15 = cmtlVar.a("useCustomUserAgent");
                elvoVar2.copyOnWrite();
                elvp elvpVar28 = (elvp) elvoVar2.instance;
                elhvVarA15.getClass();
                elvpVar28.l = elhvVarA15;
                elvpVar28.b |= 512;
                elhv elhvVarA16 = cmtlVar.a("supportMmsPriority");
                elvoVar2.copyOnWrite();
                elvp elvpVar29 = (elvp) elvoVar2.instance;
                elhvVarA16.getClass();
                elvpVar29.m = elhvVarA16;
                elvpVar29.b |= 1024;
                elhv elhvVarA17 = cmtlVar.a("enabledNotifyWapMMSC");
                elvoVar2.copyOnWrite();
                elvp elvpVar30 = (elvp) elvoVar2.instance;
                elhvVarA17.getClass();
                elvpVar30.n = elhvVarA17;
                elvpVar30.b |= 2048;
                embi embiVarB11 = cmtlVar.b("recipientLimit");
                elvoVar2.copyOnWrite();
                elvp elvpVar31 = (elvp) elvoVar2.instance;
                embiVarB11.getClass();
                elvpVar31.o = embiVarB11;
                elvpVar31.b |= 4096;
                emit emitVarC3 = cmtlVar.c("uaProfTagName");
                elvoVar2.copyOnWrite();
                elvp elvpVar32 = (elvp) elvoVar2.instance;
                emitVarC3.getClass();
                elvpVar32.p = emitVarC3;
                elvpVar32.b |= 8192;
                emit emitVarC4 = cmtlVar.c("httpParams");
                elvoVar2.copyOnWrite();
                elvp elvpVar33 = (elvp) elvoVar2.instance;
                emitVarC4.getClass();
                elvpVar33.q = emitVarC4;
                elvpVar33.b |= 16384;
                emit emitVarC5 = cmtlVar.c("naiSuffix");
                elvoVar2.copyOnWrite();
                elvp elvpVar34 = (elvp) elvoVar2.instance;
                emitVarC5.getClass();
                elvpVar34.r = emitVarC5;
                elvpVar34.b |= 32768;
                elhv elhvVarA18 = cmtlVar.a("aliasEnabled");
                elvoVar2.copyOnWrite();
                elvp elvpVar35 = (elvp) elvoVar2.instance;
                elhvVarA18.getClass();
                elvpVar35.t = elhvVarA18;
                elvpVar35.b |= 131072;
                embi embiVarB12 = cmtlVar.b("aliasMinChars");
                elvoVar2.copyOnWrite();
                elvp elvpVar36 = (elvp) elvoVar2.instance;
                embiVarB12.getClass();
                elvpVar36.u = embiVarB12;
                elvpVar36.b |= 262144;
                embi embiVarB13 = cmtlVar.b("aliasMaxChars");
                elvoVar2.copyOnWrite();
                elvp elvpVar37 = (elvp) elvoVar2.instance;
                embiVarB13.getClass();
                elvpVar37.v = embiVarB13;
                elvpVar37.b |= 524288;
                elhv elhvVarA19 = cmtlVar.a("enableMultipartSMS");
                elvoVar2.copyOnWrite();
                elvp elvpVar38 = (elvp) elvoVar2.instance;
                elhvVarA19.getClass();
                elvpVar38.w = elhvVarA19;
                elvpVar38.b |= 1048576;
                elhv elhvVarA20 = cmtlVar.a("sendMultipartSmsAsSeparateMessages");
                elvoVar2.copyOnWrite();
                elvp elvpVar39 = (elvp) elvoVar2.instance;
                elhvVarA20.getClass();
                elvpVar39.x = elhvVarA20;
                elvpVar39.b |= 2097152;
                embi embiVarB14 = cmtlVar.b("smsToMmsTextThreshold");
                elvoVar2.copyOnWrite();
                elvp elvpVar40 = (elvp) elvoVar2.instance;
                embiVarB14.getClass();
                elvpVar40.B = embiVarB14;
                elvpVar40.b |= VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
                embi embiVarB15 = cmtlVar.b("smsToMmsTextLengthThreshold");
                elvoVar2.copyOnWrite();
                elvp elvpVar41 = (elvp) elvoVar2.instance;
                embiVarB15.getClass();
                elvpVar41.C = embiVarB15;
                elvpVar41.b |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
                embi embiVarB16 = cmtlVar.b("maxMessageSize");
                elvoVar2.copyOnWrite();
                elvp elvpVar42 = (elvp) elvoVar2.instance;
                embiVarB16.getClass();
                elvpVar42.A = embiVarB16;
                elvpVar42.b |= 16777216;
                embi embiVarB17 = cmtlVar.b("maxMessageTextSize");
                elvoVar2.copyOnWrite();
                elvp elvpVar43 = (elvp) elvoVar2.instance;
                embiVarB17.getClass();
                elvpVar43.D = embiVarB17;
                elvpVar43.b |= VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS;
                embi embiVarB18 = cmtlVar.b("emailGatewaySmsToMmsTextThreshold");
                elvoVar2.copyOnWrite();
                elvp elvpVar44 = (elvp) elvoVar2.instance;
                embiVarB18.getClass();
                elvpVar44.F = embiVarB18;
                elvpVar44.b |= 536870912;
                emit emitVarC6 = cmtlVar.c("emailGatewayNumber");
                elvoVar2.copyOnWrite();
                elvp elvpVar45 = (elvp) elvoVar2.instance;
                emitVarC6.getClass();
                elvpVar45.G = emitVarC6;
                elvpVar45.b |= 1073741824;
                embi embiVarB19 = cmtlVar.b("maxSubjectLength");
                elvoVar2.copyOnWrite();
                elvp elvpVar46 = (elvp) elvoVar2.instance;
                embiVarB19.getClass();
                elvpVar46.E = embiVarB19;
                elvpVar46.b |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                elvpVar = (elvp) elvoVar2.build();
            } else if (i8 == 2) {
                elvo elvoVar3 = (elvo) elvp.a.createBuilder();
                elhv elhvVarA21 = cmtlVar.a("enabledMMS");
                elvoVar3.copyOnWrite();
                elvp elvpVar47 = (elvp) elvoVar3.instance;
                elhvVarA21.getClass();
                elvpVar47.d = elhvVarA21;
                elvpVar47.b |= 1;
                elhv elhvVarA22 = cmtlVar.a("enableGroupMms");
                elvoVar3.copyOnWrite();
                elvp elvpVar48 = (elvp) elvoVar3.instance;
                elhvVarA22.getClass();
                elvpVar48.e = elhvVarA22;
                elvpVar48.b |= 2;
                elhv elhvVarA23 = cmtlVar.a("groupChatDefaultsToMMS");
                elvoVar3.copyOnWrite();
                elvp elvpVar49 = (elvp) elvoVar3.instance;
                elhvVarA23.getClass();
                elvpVar49.f = elhvVarA23;
                elvpVar49.b |= 4;
                emit emitVarC7 = cmtlVar.c("spamForwardingNumber");
                elvoVar3.copyOnWrite();
                elvp elvpVar50 = (elvp) elvoVar3.instance;
                emitVarC7.getClass();
                elvpVar50.s = emitVarC7;
                elvpVar50.b |= 65536;
                elvpVar = (elvp) elvoVar3.build();
            } else if (i8 != 3) {
                elvo elvoVar4 = (elvo) elvp.a.createBuilder();
                elhv elhvVarA24 = cmtlVar.a("enabledMMS");
                elvoVar4.copyOnWrite();
                elvp elvpVar51 = (elvp) elvoVar4.instance;
                elhvVarA24.getClass();
                elvpVar51.d = elhvVarA24;
                elvpVar51.b |= 1;
                elhv elhvVarA25 = cmtlVar.a("enableGroupMms");
                elvoVar4.copyOnWrite();
                elvp elvpVar52 = (elvp) elvoVar4.instance;
                elhvVarA25.getClass();
                elvpVar52.e = elhvVarA25;
                elvpVar52.b |= 2;
                elhv elhvVarA26 = cmtlVar.a("groupChatDefaultsToMMS");
                elvoVar4.copyOnWrite();
                elvp elvpVar53 = (elvp) elvoVar4.instance;
                elhvVarA26.getClass();
                elvpVar53.f = elhvVarA26;
                elvpVar53.b |= 4;
                elhv elhvVarA27 = cmtlVar.a("supportMmsContentDisposition");
                elvoVar4.copyOnWrite();
                elvp elvpVar54 = (elvp) elvoVar4.instance;
                elhvVarA27.getClass();
                elvpVar54.g = elhvVarA27;
                elvpVar54.b |= 8;
                elhv elhvVarA28 = cmtlVar.a("supportHttpCharsetHeader");
                elvoVar4.copyOnWrite();
                elvp elvpVar55 = (elvp) elvoVar4.instance;
                elhvVarA28.getClass();
                elvpVar55.h = elhvVarA28;
                elvpVar55.b |= 16;
                embi embiVarB20 = cmtlVar.b("httpSocketTimeout");
                elvoVar4.copyOnWrite();
                elvp elvpVar56 = (elvp) elvoVar4.instance;
                embiVarB20.getClass();
                elvpVar56.i = embiVarB20;
                elvpVar56.b |= 32;
                embi embiVarB21 = cmtlVar.b("maxImageHeight");
                elvoVar4.copyOnWrite();
                elvp elvpVar57 = (elvp) elvoVar4.instance;
                embiVarB21.getClass();
                elvpVar57.j = embiVarB21;
                elvpVar57.b |= 64;
                embi embiVarB22 = cmtlVar.b("maxImageWidth");
                elvoVar4.copyOnWrite();
                elvp elvpVar58 = (elvp) elvoVar4.instance;
                embiVarB22.getClass();
                elvpVar58.k = embiVarB22;
                elvpVar58.b |= 128;
                elhv elhvVarA29 = cmtlVar.a("useCustomUserAgent");
                elvoVar4.copyOnWrite();
                elvp elvpVar59 = (elvp) elvoVar4.instance;
                elhvVarA29.getClass();
                elvpVar59.l = elhvVarA29;
                elvpVar59.b |= 512;
                elhv elhvVarA30 = cmtlVar.a("supportMmsPriority");
                elvoVar4.copyOnWrite();
                elvp elvpVar60 = (elvp) elvoVar4.instance;
                elhvVarA30.getClass();
                elvpVar60.m = elhvVarA30;
                elvpVar60.b |= 1024;
                elhv elhvVarA31 = cmtlVar.a("enabledNotifyWapMMSC");
                elvoVar4.copyOnWrite();
                elvp elvpVar61 = (elvp) elvoVar4.instance;
                elhvVarA31.getClass();
                elvpVar61.n = elhvVarA31;
                elvpVar61.b |= 2048;
                embi embiVarB23 = cmtlVar.b("recipientLimit");
                elvoVar4.copyOnWrite();
                elvp elvpVar62 = (elvp) elvoVar4.instance;
                embiVarB23.getClass();
                elvpVar62.o = embiVarB23;
                elvpVar62.b |= 4096;
                emit emitVarC8 = cmtlVar.c("uaProfTagName");
                elvoVar4.copyOnWrite();
                elvp elvpVar63 = (elvp) elvoVar4.instance;
                emitVarC8.getClass();
                elvpVar63.p = emitVarC8;
                elvpVar63.b |= 8192;
                emit emitVarC9 = cmtlVar.c("httpParams");
                elvoVar4.copyOnWrite();
                elvp elvpVar64 = (elvp) elvoVar4.instance;
                emitVarC9.getClass();
                elvpVar64.q = emitVarC9;
                elvpVar64.b |= 16384;
                emit emitVarC10 = cmtlVar.c("naiSuffix");
                elvoVar4.copyOnWrite();
                elvp elvpVar65 = (elvp) elvoVar4.instance;
                emitVarC10.getClass();
                elvpVar65.r = emitVarC10;
                elvpVar65.b |= 32768;
                elhv elhvVarA32 = cmtlVar.a("enabledTransID");
                elvoVar4.copyOnWrite();
                elvp elvpVar66 = (elvp) elvoVar4.instance;
                elhvVarA32.getClass();
                elvpVar66.H = elhvVarA32;
                elvpVar66.b |= Integer.MIN_VALUE;
                elhv elhvVarA33 = cmtlVar.a("mms_auto_retrieve_enabled_bool");
                elvoVar4.copyOnWrite();
                elvp elvpVar67 = (elvp) elvoVar4.instance;
                elhvVarA33.getClass();
                elvpVar67.K = elhvVarA33;
                elvpVar67.c |= 4;
                elhv elhvVarA34 = cmtlVar.a("allowChangingMmsRoamingAutoRetrieve");
                elvoVar4.copyOnWrite();
                elvp elvpVar68 = (elvp) elvoVar4.instance;
                elhvVarA34.getClass();
                elvpVar68.L = elhvVarA34;
                elvpVar68.c |= 8;
                elhv elhvVarA35 = cmtlVar.a("mmsRoamingAutoRetrieveByDefault");
                elvoVar4.copyOnWrite();
                elvp elvpVar69 = (elvp) elvoVar4.instance;
                elhvVarA35.getClass();
                elvpVar69.M = elhvVarA35;
                elvpVar69.c |= 16;
                elvpVar = (elvp) elvoVar4.build();
            } else {
                elvo elvoVar5 = (elvo) elvp.a.createBuilder();
                elhv elhvVarA36 = cmtlVar.a("enabledMMS");
                elvoVar5.copyOnWrite();
                elvp elvpVar70 = (elvp) elvoVar5.instance;
                elhvVarA36.getClass();
                elvpVar70.d = elhvVarA36;
                elvpVar70.b |= 1;
                elhv elhvVarA37 = cmtlVar.a("enableGroupMms");
                elvoVar5.copyOnWrite();
                elvp elvpVar71 = (elvp) elvoVar5.instance;
                elhvVarA37.getClass();
                elvpVar71.e = elhvVarA37;
                elvpVar71.b |= 2;
                elhv elhvVarA38 = cmtlVar.a("groupChatDefaultsToMMS");
                elvoVar5.copyOnWrite();
                elvp elvpVar72 = (elvp) elvoVar5.instance;
                elhvVarA38.getClass();
                elvpVar72.f = elhvVarA38;
                elvpVar72.b |= 4;
                elhv elhvVarA39 = cmtlVar.a("enableWapPushSI");
                elvoVar5.copyOnWrite();
                elvp elvpVar73 = (elvp) elvoVar5.instance;
                elhvVarA39.getClass();
                elvpVar73.I = elhvVarA39;
                elvpVar73.c |= 1;
                elhv elhvVarA40 = cmtlVar.a("allowEnablingWapPushSI");
                elvoVar5.copyOnWrite();
                elvp elvpVar74 = (elvp) elvoVar5.instance;
                elhvVarA40.getClass();
                elvpVar74.J = elhvVarA40;
                elvpVar74.c |= 2;
                elhv elhvVarA41 = cmtlVar.a("mms_auto_retrieve_enabled_bool");
                elvoVar5.copyOnWrite();
                elvp elvpVar75 = (elvp) elvoVar5.instance;
                elhvVarA41.getClass();
                elvpVar75.K = elhvVarA41;
                elvpVar75.c |= 4;
                elhv elhvVarA42 = cmtlVar.a("allowChangingMmsRoamingAutoRetrieve");
                elvoVar5.copyOnWrite();
                elvp elvpVar76 = (elvp) elvoVar5.instance;
                elhvVarA42.getClass();
                elvpVar76.L = elhvVarA42;
                elvpVar76.c |= 8;
                elhv elhvVarA43 = cmtlVar.a("mmsRoamingAutoRetrieveByDefault");
                elvoVar5.copyOnWrite();
                elvp elvpVar77 = (elvp) elvoVar5.instance;
                elhvVarA43.getClass();
                elvpVar77.M = elhvVarA43;
                elvpVar77.c |= 16;
                elvpVar = (elvp) elvoVar5.build();
            }
            elofVar.copyOnWrite();
            elpg elpgVar = (elpg) elofVar.instance;
            evsy evsyVar = elpg.a;
            elvpVar.getClass();
            elpgVar.T = elvpVar;
            elpgVar.d |= 131072;
        }
    }
}
