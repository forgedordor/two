package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.CalendarContract;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.conversation.draft.ComposeRowState;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SmartSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.RbmSuggestionData;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ztv implements zrc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl");
    public static final Map b = fcwa.g(new fcti(8, aaab.a), new fcti(9, aaab.b), new fcti(10, aaab.c));
    public static final Map c = fcwa.g(new fcti(aaab.a, enfj.TEXT), new fcti(aaab.b, enfj.AUDIO), new fcti(aaab.c, enfj.VIDEO));
    public static final Map d = fcwa.g(new fcti(11, enfo.WEBVIEW), new fcti(1, enfo.BROWSER));
    public final fcsu A;
    public final fcsu B;
    public final ahax C;
    public final fcsu D;
    public final fcsu E;
    public final fcsu F;
    public final fcsu G;
    public final fcsu H;
    public final zqz I;
    private final Optional J;
    private final fcsu K;
    private final fcsu L;
    private final fcsu M;
    private final fcsu N;
    private final fctc O;
    private final fctc P;
    public final fdjx e;
    public final fdjx f;
    public final Context g;
    public final Conversation h;
    public final ajlu i;
    public final ajlw j;
    public final fdpl k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final fcsu q;
    public final fcsu r;
    public final fcsu s;
    public final fcsu t;
    public final fcsu u;
    public final fcsu v;
    public final fcsu w;
    public final fcsu x;
    public final fcsu y;
    public final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ztv(fdjx fdjxVar, fdjx fdjxVar2, Context context, Conversation conversation, ajlu ajluVar, ajlw ajlwVar, fdpl fdplVar, fcsu fcsuVar, @apnu fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, Optional optional, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, final fcsu fcsuVar18, final fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, ahax ahaxVar, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, fcsu fcsuVar28, zqz zqzVar, vuc vucVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        context.getClass();
        conversation.getClass();
        ajluVar.getClass();
        ajlwVar.getClass();
        fdplVar.getClass();
        fcsuVar2.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fcsuVar15.getClass();
        fcsuVar16.getClass();
        fcsuVar17.getClass();
        fcsuVar19.getClass();
        fcsuVar20.getClass();
        fcsuVar21.getClass();
        fcsuVar22.getClass();
        fcsuVar23.getClass();
        ahaxVar.getClass();
        fcsuVar24.getClass();
        fcsuVar25.getClass();
        fcsuVar28.getClass();
        vucVar.getClass();
        this.e = fdjxVar;
        this.f = fdjxVar2;
        this.g = context;
        this.h = conversation;
        this.i = ajluVar;
        this.j = ajlwVar;
        this.k = fdplVar;
        this.l = fcsuVar;
        this.m = fcsuVar2;
        this.n = fcsuVar3;
        this.o = fcsuVar4;
        this.p = fcsuVar5;
        this.q = fcsuVar6;
        this.r = fcsuVar7;
        this.s = fcsuVar8;
        this.t = fcsuVar9;
        this.u = fcsuVar10;
        this.J = optional;
        this.K = fcsuVar11;
        this.v = fcsuVar12;
        this.w = fcsuVar13;
        this.x = fcsuVar14;
        this.y = fcsuVar15;
        this.z = fcsuVar16;
        this.A = fcsuVar17;
        this.B = fcsuVar20;
        this.L = fcsuVar21;
        this.M = fcsuVar22;
        this.N = fcsuVar23;
        this.C = ahaxVar;
        this.D = fcsuVar24;
        this.E = fcsuVar25;
        this.F = fcsuVar26;
        this.G = fcsuVar27;
        this.H = fcsuVar28;
        this.I = zqzVar;
        this.O = fctd.a(new fdae() { // from class: zro
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Optional optional2;
                Object objB = this.m.b();
                objB.getClass();
                fcsu fcsuVar29 = true != ((Boolean) objB).booleanValue() ? null : fcsuVar18;
                if (fcsuVar29 == null || (optional2 = (Optional) fcsuVar29.b()) == null) {
                    return null;
                }
                return (xgc) fdct.b(optional2);
            }
        });
        this.P = fctd.a(new fdae() { // from class: zru
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ekrg ekrgVar = ztv.a;
                return (vwj) fcsuVar19.b();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ComposeRowState o(String str, aaab aaabVar) {
        int iOrdinal = aaabVar.ordinal();
        if (iOrdinal == 0) {
            return avnr.a(avnz.a(str, fcvo.a, null), null);
        }
        if (iOrdinal == 1) {
            return avnr.a(avnz.a(str, fcvo.a, null), avob.a);
        }
        if (iOrdinal == 2) {
            return avnr.a(avnz.a(str, fcvo.a, null), avob.b);
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [fcsu, java.lang.Object] */
    @Override // defpackage.zrc
    public final dlfg a(final aldp aldpVar) {
        dlfg dlfgVarA;
        aldpVar.getClass();
        Optional optional = this.J;
        if (optional.isEmpty() || (dlfgVarA = ((ztw) optional.get().b()).a(aldpVar)) == null) {
            return null;
        }
        if (aldpVar instanceof SmartSuggestionData) {
            fdae fdaeVarB = auxh.b(new fdae() { // from class: zrp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    fdae zrtVar;
                    fdae zrvVar;
                    aldp aldpVar2 = aldpVar;
                    final SmartSuggestionData smartSuggestionData = (SmartSuggestionData) aldpVar2;
                    int iOrdinal = smartSuggestionData.l().ordinal();
                    final ztv ztvVar = this.a;
                    switch (iOrdinal) {
                        case 0:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 10:
                        case 14:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 40:
                            zrtVar = new fdae() { // from class: zsb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ekrg ekrgVar = ztv.a;
                                    return fctx.a;
                                }
                            };
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 1:
                        case 2:
                        case 15:
                        case 16:
                            zrvVar = new zrv(ztvVar, smartSuggestionData);
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 3:
                            zrtVar = new fdae() { // from class: zrx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ((vwg) ztvVar.o.b()).c(new vwe(xhc.a));
                                    return fctx.a;
                                }
                            };
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 5:
                            zrvVar = new fdae() { // from class: zrf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ((vwg) ztvVar.o.b()).c(new vwb(vvy.b, smartSuggestionData.p()));
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 9:
                            zrtVar = new fdae() { // from class: zrg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ((vwg) ztvVar.o.b()).c(vwc.a);
                                    return fctx.a;
                                }
                            };
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 11:
                            zrtVar = new fdae() { // from class: zrh
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ekrg ekrgVar = ztv.a;
                                    return fctx.a;
                                }
                            };
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 12:
                            zrvVar = new fdae() { // from class: zrk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ztv ztvVar2 = ztvVar;
                                    SmartSuggestionData smartSuggestionData2 = smartSuggestionData;
                                    ztvVar2.k(smartSuggestionData2.o(), smartSuggestionData2.u());
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 13:
                            zrtVar = new zrt(ztvVar);
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 22:
                            zrvVar = new fdae() { // from class: zri
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ((cpez) ztvVar.r.b()).e(smartSuggestionData, eyzv.CONVERSATION_VIEW);
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 23:
                            zrvVar = new fdae() { // from class: zrj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    SmartSuggestionData smartSuggestionData2 = smartSuggestionData;
                                    if (smartSuggestionData2.m().c == 19) {
                                        ezgi ezgiVarM = smartSuggestionData2.m();
                                        ezbn ezbnVar = ezgiVarM.c == 19 ? (ezbn) ezgiVarM.d : ezbn.a;
                                        ezbnVar.getClass();
                                        ezpz ezpzVarA = eykd.a(ezbnVar);
                                        String str = ezbnVar.e;
                                        String strB = smartSuggestionData2.b();
                                        Uri.Builder builderBuildUpon = fdbq.f("android.intent.action.INSERT", "android.intent.action.VIEW") ? CalendarContract.CONTENT_URI.buildUpon() : CalendarContract.Events.CONTENT_URI.buildUpon();
                                        Intent intent = new Intent("android.intent.action.INSERT");
                                        if (ezpzVarA != null) {
                                            Calendar calendar = Calendar.getInstance();
                                            calendar.getClass();
                                            int i = 0;
                                            calendar.set(13, 0);
                                            calendar.set(14, 0);
                                            int i2 = ezpzVarA.b;
                                            boolean z = (i2 & 2) != 0;
                                            int i3 = i2 & 1;
                                            if (z) {
                                                if (i3 != 0) {
                                                    eyaz eyazVar = ezpzVarA.c;
                                                    if (eyazVar == null) {
                                                        eyazVar = eyaz.a;
                                                    }
                                                    eyazVar.getClass();
                                                    cwsv.a(calendar, eyazVar);
                                                    eybm eybmVar = ezpzVarA.d;
                                                    if (eybmVar == null) {
                                                        eybmVar = eybm.a;
                                                    }
                                                    eybmVar.getClass();
                                                    cwsv.b(calendar, eybmVar);
                                                }
                                                intent = cwsu.a("android.intent.action.INSERT", Long.valueOf(calendar.getTimeInMillis()), null);
                                            } else {
                                                i = i3;
                                            }
                                            if (z) {
                                                eybm eybmVar2 = ezpzVarA.d;
                                                if (eybmVar2 == null) {
                                                    eybmVar2 = eybm.a;
                                                }
                                                eybmVar2.getClass();
                                                cwsv.b(calendar, eybmVar2);
                                            } else if (i != 0) {
                                                calendar.clear();
                                                eyaz eyazVar2 = ezpzVarA.c;
                                                if (eyazVar2 == null) {
                                                    eyazVar2 = eyaz.a;
                                                }
                                                eyazVar2.getClass();
                                                cwsv.a(calendar, eyazVar2);
                                            }
                                            intent = cwsu.a("android.intent.action.INSERT", Long.valueOf(calendar.getTimeInMillis()), null);
                                        } else {
                                            intent.setData(builderBuildUpon.build());
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            intent.putExtra("eventLocation", str);
                                        }
                                        ztv ztvVar2 = ztvVar;
                                        Context context = ztvVar2.g;
                                        intent.putExtra("description", context.getString(R.string.calendar_suggestion_event_description));
                                        diel dielVar = (diel) dieo.a.createBuilder();
                                        dielVar.copyOnWrite();
                                        dieo.a((dieo) dielVar.instance);
                                        diem diemVar = (diem) dien.a.createBuilder();
                                        String string = context.getString(R.string.calendar_suggestion_event_chat_title);
                                        diemVar.copyOnWrite();
                                        dien dienVar = (dien) diemVar.instance;
                                        string.getClass();
                                        dienVar.b |= 16;
                                        dienVar.c = string;
                                        dielVar.copyOnWrite();
                                        dieo dieoVar = (dieo) dielVar.instance;
                                        dien dienVar2 = (dien) diemVar.build();
                                        dienVar2.getClass();
                                        dieoVar.h = dienVar2;
                                        dieoVar.b |= 16384;
                                        if (intent.hasExtra(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE)) {
                                            String stringExtra = intent.getStringExtra(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE);
                                            stringExtra.getClass();
                                            dielVar.copyOnWrite();
                                            dieo dieoVar2 = (dieo) dielVar.instance;
                                            dieoVar2.b |= 4;
                                            dieoVar2.c = stringExtra;
                                        }
                                        if (intent.hasExtra("eventLocation")) {
                                            String stringExtra2 = intent.getStringExtra("eventLocation");
                                            stringExtra2.getClass();
                                            dielVar.copyOnWrite();
                                            dieo dieoVar3 = (dieo) dielVar.instance;
                                            dieoVar3.b |= 128;
                                            dieoVar3.f = stringExtra2;
                                        }
                                        if (intent.hasExtra("description")) {
                                            String stringExtra3 = intent.getStringExtra("description");
                                            stringExtra3.getClass();
                                            dielVar.copyOnWrite();
                                            dieo dieoVar4 = (dieo) dielVar.instance;
                                            dieoVar4.b |= 256;
                                            dieoVar4.g = stringExtra3;
                                        }
                                        if (intent.hasExtra("beginTime")) {
                                            long longExtra = intent.getLongExtra("beginTime", 0L);
                                            dielVar.copyOnWrite();
                                            dieo dieoVar5 = (dieo) dielVar.instance;
                                            dieoVar5.b |= 16;
                                            dieoVar5.d = longExtra;
                                        }
                                        if (intent.hasExtra("endTime")) {
                                            long longExtra2 = intent.getLongExtra("endTime", 0L);
                                            dielVar.copyOnWrite();
                                            dieo dieoVar6 = (dieo) dielVar.instance;
                                            dieoVar6.b |= 32;
                                            dieoVar6.e = longExtra2;
                                        }
                                        evsn evsnVarBuild = dielVar.build();
                                        evsnVarBuild.getClass();
                                        intent.putExtra("proto", ((dieo) evsnVarBuild).toByteArray());
                                        auvw.k(ztvVar2.f, null, null, new zts(ztvVar2, intent, strB, null), 3);
                                    }
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 34:
                            zrvVar = new fdae() { // from class: zrl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    SmartSuggestionData smartSuggestionData2 = smartSuggestionData;
                                    String strD = smartSuggestionData2.d();
                                    if (strD != null) {
                                        ztv ztvVar2 = ztvVar;
                                        if (((Boolean) ((cczi) crbf.as.get()).e()).booleanValue()) {
                                            new zrv(ztvVar2, smartSuggestionData2).invoke();
                                        } else {
                                            auvw.k(ztvVar2.f, null, null, new zsr(ztvVar2, strD, null), 3);
                                        }
                                    }
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 35:
                            zrvVar = new fdae() { // from class: zre
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ztv ztvVar2 = ztvVar;
                                    auvw.k(ztvVar2.f, null, null, new zsp(ztvVar2, smartSuggestionData, null), 3);
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 36:
                            zrtVar = new fdae() { // from class: zrm
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ztv ztvVar2 = ztvVar;
                                    auvw.k(ztvVar2.f, null, null, new zsn(ztvVar2, null), 3);
                                    return fctx.a;
                                }
                            };
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 37:
                            zrvVar = new fdae() { // from class: zry
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ztvVar.j(smartSuggestionData.q());
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case 38:
                            zrvVar = new fdae() { // from class: zrz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ezgi ezgiVarM = smartSuggestionData.m();
                                    int iA = ezek.a((ezgiVarM.c == 31 ? (ezel) ezgiVarM.d : ezel.a).b);
                                    if (iA == 0) {
                                        iA = 1;
                                    }
                                    ztv ztvVar2 = ztvVar;
                                    int i = iA - 2;
                                    if (i == 1) {
                                        ((uvn) ztvVar2.F.b()).c();
                                    } else if (i == 2) {
                                        ((uvn) ztvVar2.F.b()).b();
                                    }
                                    ((vwg) ztvVar2.o.b()).c(vvz.a);
                                    return fctx.a;
                                }
                            };
                            zrtVar = zrvVar;
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        case Maneuver.TYPE_DESTINATION /* 39 */:
                            zrtVar = new fdae() { // from class: zsa
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ((vwg) ztvVar.o.b()).c(vwa.a);
                                    return fctx.a;
                                }
                            };
                            zrtVar.invoke();
                            auvw.k(ztvVar.f, null, null, new zse(ztvVar, aldpVar2, null), 3);
                            return fctx.a;
                        default:
                            throw new fctg();
                    }
                }
            }, this.f);
            if (dlfgVarA instanceof dlfk) {
                return dlfk.e((dlfk) dlfgVarA, fdaeVarB);
            }
            if (dlfgVarA instanceof dlfq) {
                return dlfq.e((dlfq) dlfgVarA, fdaeVarB);
            }
            if (dlfgVarA instanceof dldf) {
                return dldf.b((dldf) dlfgVarA, fdaeVarB);
            }
            throw new fctg();
        }
        if (!(aldpVar instanceof RbmSuggestionData)) {
            return null;
        }
        final RbmSuggestionData rbmSuggestionData = (RbmSuggestionData) aldpVar;
        fdae fdaeVarB2 = auxh.b(new fdae() { // from class: zrd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                RbmSuggestionData rbmSuggestionData2 = rbmSuggestionData;
                ztv ztvVar = this.a;
                auvw.k(ztvVar.e, null, null, new ztq(rbmSuggestionData2, ztvVar, null), 3);
                return fctx.a;
            }
        }, this.f);
        if (dlfgVarA instanceof dlfk) {
            return dlfk.e((dlfk) dlfgVarA, fdaeVarB2);
        }
        if (dlfgVarA instanceof dlfq) {
            return dlfq.e((dlfq) dlfgVarA, fdaeVarB2);
        }
        Objects.toString(dlfgVarA);
        throw new IllegalArgumentException("Unsupported RBM suggestion UI data type: ".concat(dlfgVarA.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [fcsu, java.lang.Object] */
    @Override // defpackage.zrc
    public final dlfg b(final alff alffVar) {
        dlfg dlfgVarB = ((ztw) this.J.get().b()).b(alffVar);
        fdae fdaeVarB = auxh.b(new fdae() { // from class: zrs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ztv ztvVar = this.a;
                auvw.m(ztvVar.f, null, new zsf(ztvVar, alffVar, null), 3);
                return fctx.a;
            }
        }, this.f);
        if (dlfgVarB instanceof dlfk) {
            return dlfk.e((dlfk) dlfgVarB, fdaeVarB);
        }
        if (dlfgVarB instanceof dlfq) {
            return dlfq.e((dlfq) dlfgVarB, fdaeVarB);
        }
        if (dlfgVarB instanceof dldf) {
            return dldf.b((dldf) dlfgVarB, fdaeVarB);
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final vwj c() {
        Object objA = this.P.a();
        objA.getClass();
        return (vwj) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final xgc d() {
        return (xgc) this.O.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(RbmSuggestionData rbmSuggestionData, fcxy fcxyVar) throws Throwable {
        zsc zscVar;
        if (fcxyVar instanceof zsc) {
            zscVar = (zsc) fcxyVar;
            int i = zscVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zscVar.c = i - Integer.MIN_VALUE;
            } else {
                zscVar = new zsc(this, fcxyVar);
            }
        }
        Object obj = zscVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zscVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ConversationSuggestion conversationSuggestion = rbmSuggestionData.b;
            Intent intentC = null;
            if ((true != conversationSuggestion.canUseFallbackUrl() ? null : conversationSuggestion) != null) {
                cwtj cwtjVar = (cwtj) this.K.b();
                if (!conversationSuggestion.canUseFallbackUrl()) {
                    cqbd cqbdVarC = cwtj.a.c();
                    cqbdVarC.I("Suggestion is not a type that supports fallback urls. Cannot create fallback url intent");
                    cqbdVarC.N("suggestion", rbmSuggestionData);
                    cqbdVarC.r();
                } else if (conversationSuggestion.hasFallbackUrl()) {
                    String propertyValue = conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_FALLBACK_URL);
                    if (TextUtils.isEmpty(propertyValue)) {
                        cqbd cqbdVarC2 = cwtj.a.c();
                        cqbdVarC2.I("Suggestion somehow has empty fallback url. Cannot create fallback url intent.");
                        cqbdVarC2.N("suggestion", rbmSuggestionData);
                        cqbdVarC2.r();
                    } else {
                        intentC = cwtjVar.b.c(propertyValue);
                    }
                } else {
                    cqbd cqbdVarC3 = cwtj.a.c();
                    cqbdVarC3.I("Suggestion has no fallback url. Cannot create fallback url intent.");
                    cqbdVarC3.N("suggestion", rbmSuggestionData);
                    cqbdVarC3.r();
                }
                if (intentC != null) {
                    if (((cpbz) this.v.b()).e(intentC)) {
                        return true;
                    }
                    ((ekrd) a.j().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl", "attemptFallbackUrlIntent", 979, "SuggestionUiAdapterImpl.kt")).t("No app on device seems able to handle this action %s.", rbmSuggestionData);
                    aaft aaftVar = (aaft) this.w.b();
                    String string = this.g.getString(R.string.business_action_failed_to_launch);
                    string.getClass();
                    aafw aafwVar = new aafw(string, null, false, 2, null, 109);
                    zscVar.c = 1;
                    if (aaftVar.a(aafwVar, zscVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            return false;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(RbmSuggestionData rbmSuggestionData, fcxy fcxyVar) {
        ConversationSuggestion conversationSuggestion = rbmSuggestionData.b;
        int suggestionType = conversationSuggestion.getSuggestionType();
        Intent intentA = suggestionType != 1 ? suggestionType != 2 ? suggestionType != 3 ? suggestionType != 4 ? null : ((cwtj) this.K.b()).a(rbmSuggestionData) : ((cwtj) this.K.b()).b(rbmSuggestionData) : ((cwtj) this.K.b()).c(rbmSuggestionData) : ((cwtj) this.K.b()).d(rbmSuggestionData);
        if (intentA == null || !((cpbz) this.v.b()).e(intentA)) {
            return e(rbmSuggestionData, fcxyVar);
        }
        m(conversationSuggestion.getSuggestionType());
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(RbmSuggestionData rbmSuggestionData, fcxy fcxyVar) throws Throwable {
        zsj zsjVar;
        String propertyValue;
        RbmSuggestionData rbmSuggestionData2 = rbmSuggestionData;
        if (fcxyVar instanceof zsj) {
            zsjVar = (zsj) fcxyVar;
            int i = zsjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zsjVar.c = i - Integer.MIN_VALUE;
            } else {
                zsjVar = new zsj(this, fcxyVar);
            }
        }
        Object objA = zsjVar.a;
        Object obj = fcyl.a;
        int i2 = zsjVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ConversationSuggestion conversationSuggestion = rbmSuggestionData2.b;
            propertyValue = conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
            if (propertyValue == null) {
                return false;
            }
            String propertyValue2 = conversationSuggestion.getPropertyValue(ConversationSuggestion.SUGGESTION_PROPERTY_OPEN_URL_VIEW_MODE);
            m(conversationSuggestion.getSuggestionType());
            aspd aspdVar = (aspd) this.E.b();
            zsjVar.d = rbmSuggestionData2;
            zsjVar.e = propertyValue;
            zsjVar.c = 1;
            objA = aspdVar.a(propertyValue, propertyValue2, zsjVar);
            if (objA != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        String str = zsjVar.e;
        RbmSuggestionData rbmSuggestionData3 = zsjVar.d;
        fctl.b(objA);
        propertyValue = str;
        rbmSuggestionData2 = rbmSuggestionData3;
        if (((Boolean) objA).booleanValue()) {
            return true;
        }
        HashMap map = new HashMap();
        map.put(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, propertyValue);
        String strG = rbmSuggestionData2.g();
        MessageIdType messageIdType = rbmSuggestionData2.c;
        RbmSuggestionData rbmSuggestionData4 = new RbmSuggestionData(ConversationSuggestion.createRbmConversationSuggestion(1, (HashMap<String, String>) map, (String) null, (String) null, strG, messageIdType.toString()), messageIdType, null, 4, null);
        zsjVar.d = null;
        zsjVar.e = null;
        zsjVar.c = 2;
        Object objF = f(rbmSuggestionData4, zsjVar);
        return objF == obj ? obj : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(dnvg dnvgVar, fcxy fcxyVar) throws Throwable {
        ztr ztrVar;
        if (fcxyVar instanceof ztr) {
            ztrVar = (ztr) fcxyVar;
            int i = ztrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ztrVar.c = i - Integer.MIN_VALUE;
            } else {
                ztrVar = new ztr(this, fcxyVar);
            }
        }
        Object objA = ztrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ztrVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            vvr vvrVar = new vvr(dnvgVar, new vvq(vuc.a(), (Uri) null, (ejxm) null, (fdkf) null, 62));
            vwj vwjVarC = c();
            ztrVar.c = 1;
            objA = vwjVarC.a(vvrVar, ztrVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        if (!((Boolean) objA).booleanValue()) {
            ((ekrd) a.i().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl", "sendPhotomojiSticker", 782, "SuggestionUiAdapterImpl.kt")).q("Failed to send photomoji suggestion");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(aoer aoerVar, String str, ComposeRowState composeRowState, fcxy fcxyVar) throws Throwable {
        ztt zttVar;
        if (fcxyVar instanceof ztt) {
            zttVar = (ztt) fcxyVar;
            int i = zttVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zttVar.c = i - Integer.MIN_VALUE;
            } else {
                zttVar = new ztt(this, fcxyVar);
            }
        }
        Object objC = zttVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zttVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarO = ((ajln) this.N.b()).o(Optional.ofNullable(aoerVar), ekgb.r(((anty) this.M.b()).h(((alrj) this.L.b()).n(str))), null);
            eijuVarO.getClass();
            zttVar.d = composeRowState;
            zttVar.c = 1;
            objC = fdxs.c(eijuVarO, zttVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            composeRowState = zttVar.d;
            fctl.b(objC);
        }
        ((afzc) this.s.b()).h(new agbq(new agbs(((Conversation) objC).d(), true, true, 7, composeRowState, false, false, 450)));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(String str) {
        auvw.k(this.f, null, null, new zsd(this, str, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(String str, String str2) {
        auvw.k(this.e, null, null, new zsg(this, str, str2, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(aaab aaabVar) {
        auvw.k(this.e, null, null, new zsl(this, aaabVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i) {
        if (i == 1 || i == 11) {
            auvw.k(this.e, null, null, new zsm(this, i, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object n(final aaab aaabVar, final String str, final String str2) {
        if (str == null) {
            return false;
        }
        this.C.b(new fdap() { // from class: zrr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((ahat) obj).getClass();
                final ztv ztvVar = this;
                final String str3 = str;
                final String str4 = str2;
                final aaab aaabVar2 = aaabVar;
                return new zzy(new fdae() { // from class: zrq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ztv ztvVar2 = ztvVar;
                        auvw.k(ztvVar2.e, null, null, new zsi(ztvVar2, str3, str4, aaabVar2, null), 3);
                        return fctx.a;
                    }
                }, str3, aaabVar2);
            }
        });
        l(aaabVar);
        return true;
    }
}
