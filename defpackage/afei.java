package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.widget.Toast;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.lighterconversation.LaunchLighterConversationActivity;
import com.google.android.apps.messaging.lighterconversation.LighterConversationActivity;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afei implements efzm {
    public final LaunchLighterConversationActivity c;
    public final fcsu d;
    public final fcsu e;
    public final Optional f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public boolean j = false;
    public boolean k = false;
    public int l = 1;
    private final efxf o;
    private final fcsu p;
    private static final dzfh m = new dzfh("LaunchLighterConversationActivity_ESI");
    private static final dzfh n = new dzfh("LaunchLighterConversationActivity");
    public static final dzfh a = new dzfh("LaunchLighterConversationActivity_noAccount");
    public static final cqce b = cqce.g("Lighter", "LaunchLighterConversationActivity");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afei(LaunchLighterConversationActivity launchLighterConversationActivity, efxf efxfVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        this.c = launchLighterConversationActivity;
        this.o = efxfVar;
        this.d = fcsuVar;
        this.e = fcsuVar3;
        this.f = (Optional) fcsuVar4.b();
        this.g = fcsuVar5;
        this.p = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        if (cdpn.a()) {
            egap egapVarF = egaq.f(launchLighterConversationActivity);
            egapVarF.d(cdqr.class);
            egapVarF.d(acbm.class);
            efxfVar.g(egapVarF.a());
            efxfVar.e(this);
            efxfVar.e(new egkb(((cdqr) fcsuVar2.b()).a));
            if (((Boolean) fcsuVar7.b()).booleanValue()) {
                return;
            }
            dztc.a.d(n);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    @Override // defpackage.efzm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(efzk efzkVar) {
        LaunchLighterConversationActivity launchLighterConversationActivity = this.c;
        char c = 0;
        boolean booleanExtra = launchLighterConversationActivity.getIntent().getBooleanExtra("use_default_account_selector", false);
        if (((Boolean) this.h.b()).booleanValue()) {
            dztc.a.d(booleanExtra ? n : m);
        }
        launchLighterConversationActivity.getIntent().removeExtra("use_default_account_selector");
        final Intent intent = launchLighterConversationActivity.getIntent();
        if (intent == null) {
            b.r("intent is null.");
            launchLighterConversationActivity.finish();
            return;
        }
        final String action = intent.getAction();
        if (action == null) {
            b.r("intent action is null.");
            launchLighterConversationActivity.finish();
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1908079756) {
            c = (iHashCode == 2634405 && action.equals("VIEW")) ? (char) 1 : (char) 65535;
        } else if (!action.equals("com.google.business.ACTION_INITIATE_BUSINESS_CHAT")) {
        }
        if (c != 0 && c != 1) {
            launchLighterConversationActivity.finish();
            return;
        }
        ((ajfo) this.p.b()).d(ajfo.A);
        final efwo efwoVarA = efzkVar.a();
        Optional optional = this.f;
        if (optional.isEmpty()) {
            b.r("finish activity, no account is present");
            launchLighterConversationActivity.finish();
        } else {
            b.m("Checking capability for account");
            auvh.h(((cdpy) optional.get()).b(efwoVarA).i(new eooz() { // from class: afef
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    final afei afeiVar = this.a;
                    if (!zBooleanValue) {
                        afei.b.r("This account does not have the capability to use BM");
                        afeiVar.e("ACCOUNT_CAPABILITY_FAILURE");
                        return eijx.e(true);
                    }
                    final efwo efwoVar = efwoVarA;
                    final String str = action;
                    final Intent intent2 = intent;
                    afei.b.m("Checking authentication for account.");
                    eiju eijuVarA = ((cdiq) afeiVar.d.b()).a(efwoVar);
                    ejvr ejvrVar = new ejvr() { // from class: afee
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            cdjb cdjbVar = (cdjb) obj2;
                            if (!(cdjbVar instanceof cdja)) {
                                return true;
                            }
                            afei afeiVar2 = afeiVar;
                            afei.b.r("The password of the user account was invalid. Showing dialog.");
                            afeiVar2.c.getIntent().putExtra("android.intent.extra.INTENT", ((cdja) cdjbVar).b);
                            afeiVar2.e("PASSWORD_INVALID");
                            return false;
                        }
                    };
                    fcsu fcsuVar = afeiVar.g;
                    return eijuVarA.h(ejvrVar, (Executor) fcsuVar.b()).i(new eooz() { // from class: afdz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            if (!((Boolean) obj2).booleanValue()) {
                                afei.b.r("This account's authentication is not valid.");
                                return eijx.e(false);
                            }
                            final efwo efwoVar2 = efwoVar;
                            final String str2 = str;
                            final Intent intent3 = intent2;
                            final afei afeiVar2 = afeiVar;
                            afei.b.m("Attempting to register account");
                            return ((cdpy) afeiVar2.f.get()).d(efwoVar2).h(new ejvr() { // from class: afeh
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Type inference failed for r10v13. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r10v15. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r10v17. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r10v20. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r10v23. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r10v26. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r11v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r13v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r14v0. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX DEBUG: Type inference failed for r5v8. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:103:0x039a  */
                                /* JADX WARN: Removed duplicated region for block: B:108:0x03c7  */
                                /* JADX WARN: Removed duplicated region for block: B:109:0x03db  */
                                /* JADX WARN: Removed duplicated region for block: B:113:0x0409  */
                                /* JADX WARN: Removed duplicated region for block: B:124:0x0455  */
                                /* JADX WARN: Removed duplicated region for block: B:125:0x045e  */
                                /* JADX WARN: Removed duplicated region for block: B:145:0x02e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
                                /* JADX WARN: Removed duplicated region for block: B:81:0x02de  */
                                /* JADX WARN: Type inference failed for: r10v46, types: [android.os.Parcelable, dwpx, java.lang.Object] */
                                /* JADX WARN: Type inference failed for: r10v47 */
                                /* JADX WARN: Type inference failed for: r10v48 */
                                /* JADX WARN: Type inference failed for: r10v49 */
                                /* JADX WARN: Type inference failed for: r1v5, types: [android.content.Intent] */
                                @Override // defpackage.ejvr
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object apply(Object obj3) throws Throwable {
                                    char c2;
                                    char c3;
                                    Throwable th;
                                    final String strJ;
                                    Object objC;
                                    Optional optional2;
                                    Optional optional3;
                                    Optional optionalOfNullable;
                                    Boolean bool;
                                    long j;
                                    long j2;
                                    Optional optional4;
                                    Intent intent4;
                                    Optional optional5;
                                    long j3;
                                    ejwi ejwiVarJ;
                                    final ejwi ejwiVarA;
                                    long j4;
                                    eymb eymbVarA;
                                    String str3;
                                    long j5;
                                    String str4;
                                    evqe evqeVar;
                                    eyrz eyrzVar;
                                    dvqa dvqaVar;
                                    char cA;
                                    Throwable th2;
                                    Map map;
                                    ?? r10;
                                    Optional optional6 = (Optional) obj3;
                                    boolean zIsEmpty = optional6.isEmpty();
                                    final afei afeiVar3 = afeiVar2;
                                    if (zIsEmpty) {
                                        afei.b.r("Failed to register user account to the Tachyon server. Showing dialog.");
                                        afeiVar3.e("FAILED_TO_REGISTER");
                                        return true;
                                    }
                                    String str5 = str2;
                                    final dwje dwjeVar = (dwje) optional6.get();
                                    Optional optionalEmpty = Optional.empty();
                                    Optional optionalEmpty2 = Optional.empty();
                                    Optional optionalEmpty3 = Optional.empty();
                                    int iHashCode2 = str5.hashCode();
                                    if (iHashCode2 != -1908079756) {
                                        c2 = (iHashCode2 == 2634405 && str5.equals("VIEW")) ? (char) 1 : (char) 65535;
                                    } else if (str5.equals("com.google.business.ACTION_INITIATE_BUSINESS_CHAT")) {
                                        c2 = 0;
                                    }
                                    String str6 = "";
                                    if (c2 == 0) {
                                        Intent intent5 = intent3;
                                        eymb eymbVarA2 = cdpw.a(intent5);
                                        if (eymbVarA2 == null) {
                                            strJ = "";
                                            c3 = 0;
                                            th = null;
                                        } else {
                                            eypt eyptVar = eymbVarA2.c;
                                            if (eyptVar == null) {
                                                eyptVar = eypt.a;
                                            }
                                            eyps eypsVar = (eyps) eyptVar.toBuilder();
                                            eypsVar.copyOnWrite();
                                            c3 = 0;
                                            ((eypt) eypsVar.instance).e = "GMM";
                                            eypt eyptVar2 = (eypt) eypsVar.build();
                                            eyrs eyrsVar = (eyrs) eyrx.a.createBuilder();
                                            eyrsVar.copyOnWrite();
                                            eyrx eyrxVar = (eyrx) eyrsVar.instance;
                                            eyptVar2.getClass();
                                            eyrxVar.c = eyptVar2;
                                            eyrxVar.b |= 1;
                                            eypk eypkVar = (eypk) eypl.a.createBuilder();
                                            evta evtaVar = eymbVarA2.d;
                                            eypkVar.copyOnWrite();
                                            th = null;
                                            eypl eyplVar = (eypl) eypkVar.instance;
                                            evta evtaVar2 = eyplVar.b;
                                            if (!evtaVar2.c()) {
                                                eyplVar.b = evsn.mutableCopy(evtaVar2);
                                            }
                                            evpz.addAll(evtaVar, eyplVar.b);
                                            eypl eyplVar2 = (eypl) eypkVar.build();
                                            eyrsVar.copyOnWrite();
                                            eyrx eyrxVar2 = (eyrx) eyrsVar.instance;
                                            eyplVar2.getClass();
                                            eyrxVar2.e = eyplVar2;
                                            eyrxVar2.b |= 2;
                                            String str7 = eymbVarA2.b;
                                            eyrsVar.copyOnWrite();
                                            eyrx eyrxVar3 = (eyrx) eyrsVar.instance;
                                            str7.getClass();
                                            eyrxVar3.g = str7;
                                            long j6 = eymbVarA2.g;
                                            eyrsVar.copyOnWrite();
                                            ((eyrx) eyrsVar.instance).i = j6;
                                            Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(eymbVarA2.h);
                                            eyrsVar.copyOnWrite();
                                            eyrx eyrxVar4 = (eyrx) eyrsVar.instance;
                                            evub evubVar = eyrxVar4.f;
                                            if (!evubVar.b) {
                                                eyrxVar4.f = evubVar.a();
                                            }
                                            eyrxVar4.f.putAll(mapUnmodifiableMap);
                                            Map mapUnmodifiableMap2 = DesugarCollections.unmodifiableMap(eymbVarA2.e);
                                            eyrsVar.copyOnWrite();
                                            eyrx eyrxVar5 = (eyrx) eyrsVar.instance;
                                            evub evubVar2 = eyrxVar5.h;
                                            if (!evubVar2.b) {
                                                eyrxVar5.h = evubVar2.a();
                                            }
                                            eyrxVar5.h.putAll(mapUnmodifiableMap2);
                                            Map mapUnmodifiableMap3 = DesugarCollections.unmodifiableMap(eymbVarA2.f);
                                            eyrsVar.copyOnWrite();
                                            eyrx eyrxVar6 = (eyrx) eyrsVar.instance;
                                            evub evubVar3 = eyrxVar6.d;
                                            if (!evubVar3.b) {
                                                eyrxVar6.d = evubVar3.a();
                                            }
                                            eyrxVar6.d.putAll(mapUnmodifiableMap3);
                                            evqs evqsVar = eymbVarA2.i;
                                            eyrsVar.copyOnWrite();
                                            eyrx eyrxVar7 = (eyrx) eyrsVar.instance;
                                            evqsVar.getClass();
                                            eyrxVar7.j = evqsVar;
                                            strJ = eldz.f.g().j(((eyrx) eyrsVar.build()).toByteArray());
                                        }
                                        if (TextUtils.isEmpty(strJ)) {
                                            afei.b.m("Unable to get the lighter conversation intent string from the intent");
                                            bool = true;
                                            str3 = "";
                                            th2 = th;
                                        } else {
                                            ejwi ejwiVarA2 = ((dvop) ((dvhb) afeiVar3.e.b()).c()).b.a(dwjeVar, strJ);
                                            if (ejwiVarA2.g()) {
                                                objC = ejwiVarA2.c();
                                            } else {
                                                cdpw.a.m("Unable to parse the lighter conversation intent string");
                                                objC = th;
                                            }
                                            if (((Boolean) afeiVar3.i.b()).booleanValue()) {
                                                try {
                                                    map = DesugarCollections.unmodifiableMap(((eyrx) evsn.parseFrom(eyrx.a, Base64.decode(strJ, 8), evrr.a())).h);
                                                } catch (evtj | IllegalArgumentException unused) {
                                                    cdpw.a.r("Failed to parse LighterConversationIntent from lighterConversationIntentString. Returns default instance.");
                                                    map = new HashMap();
                                                }
                                                Optional optionalOfNullable2 = Optional.ofNullable((String) map.get("smart_context_image_url"));
                                                Optional optionalOfNullable3 = Optional.ofNullable((String) map.get("smart_context_sub_title"));
                                                optionalOfNullable = Optional.ofNullable((String) map.get("smart_context_title"));
                                                optional2 = optionalOfNullable2;
                                                optional3 = optionalOfNullable3;
                                            } else {
                                                optional2 = optionalEmpty;
                                                optional3 = optionalEmpty2;
                                                optionalOfNullable = optionalEmpty3;
                                            }
                                            if (objC == null) {
                                                afei.b.m("Unable to get the Conversation from the intent");
                                                bool = true;
                                                optionalEmpty = optional2;
                                                optionalEmpty2 = optional3;
                                                str3 = "";
                                                th2 = th;
                                                optionalEmpty3 = optionalOfNullable;
                                            } else {
                                                dwna dwnaVar = (dwna) objC;
                                                Map map2 = dwnaVar.i;
                                                Iterator it = map2.keySet().iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        break;
                                                    }
                                                    String str8 = (String) it.next();
                                                    if ("gws_event_id".equals(str8)) {
                                                        byte[] bArr = (byte[]) map2.get(str8);
                                                        if (bArr != null) {
                                                            try {
                                                                eyor eyorVar = (eyor) evsn.parseFrom(eyor.a, bArr, evrr.a());
                                                                j2 = eyorVar.b;
                                                                try {
                                                                    bool = true;
                                                                    optional4 = optional2;
                                                                    j = eyorVar.c;
                                                                    j2 = j2;
                                                                } catch (evtj unused2) {
                                                                    bool = true;
                                                                    cdpw.a.m("Unable to get ConversationIntentEntryPoint from the Conversation");
                                                                    optional4 = optional2;
                                                                    j = 0;
                                                                    cdph cdphVar = new cdph(j2, j);
                                                                    long j7 = cdphVar.a;
                                                                    long j8 = cdphVar.b;
                                                                    fcsu fcsuVar2 = afeiVar3.e;
                                                                    dviq dviqVarC = ((dvhb) fcsuVar2.b()).c();
                                                                    String str9 = (String) dwjeVar.c().b().c();
                                                                    intent4 = intent5;
                                                                    evqeVar = (evqe) DesugarCollections.unmodifiableMap(dwdo.e(strJ).d).get("lighter_system_key");
                                                                    if (evqeVar != null) {
                                                                    }
                                                                    j3 = j7;
                                                                    String str10 = (String) ejwiVarJ.e("");
                                                                    final dvop dvopVar = (dvop) ((dvhb) fcsuVar2.b()).c();
                                                                    ejwiVarA = dvopVar.b.a(dwjeVar, strJ);
                                                                    if (ejwiVarA.g()) {
                                                                    }
                                                                    final dwpx dwpxVar = dwnaVar.a;
                                                                    j4 = j8;
                                                                    final boolean zC = fbel.c();
                                                                    if (fbfm.a.get().q()) {
                                                                    }
                                                                    eymbVarA = cdpw.a(intent4);
                                                                    if (eymbVarA != null) {
                                                                    }
                                                                    str3 = str10;
                                                                    optionalEmpty2 = optional3;
                                                                    optionalEmpty3 = optionalOfNullable;
                                                                    optionalEmpty = optional5;
                                                                    j5 = j3;
                                                                    r10 = dwpxVar;
                                                                    r10.getClass();
                                                                    if (dwjeVar.c().g().contains(r10.a())) {
                                                                    }
                                                                    return bool;
                                                                }
                                                            } catch (evtj unused3) {
                                                                bool = true;
                                                                j2 = 0;
                                                            }
                                                        }
                                                    }
                                                }
                                                bool = true;
                                                optional4 = optional2;
                                                j2 = 0;
                                                j = 0;
                                                cdph cdphVar2 = new cdph(j2, j);
                                                long j72 = cdphVar2.a;
                                                long j82 = cdphVar2.b;
                                                fcsu fcsuVar22 = afeiVar3.e;
                                                dviq dviqVarC2 = ((dvhb) fcsuVar22.b()).c();
                                                String str92 = (String) dwjeVar.c().b().c();
                                                try {
                                                    intent4 = intent5;
                                                    evqeVar = (evqe) DesugarCollections.unmodifiableMap(dwdo.e(strJ).d).get("lighter_system_key");
                                                } catch (evtj e) {
                                                    intent4 = intent5;
                                                    optional5 = optional4;
                                                    j3 = j72;
                                                    dvhv.d("TyMsgClient", "Unable to parse Lighter Intent", e);
                                                    ejwiVarJ = ejud.a;
                                                }
                                                if (evqeVar != null) {
                                                    ejwiVarJ = ejud.a;
                                                    optional5 = optional4;
                                                } else {
                                                    try {
                                                        evqs evqsVar2 = evqeVar.c;
                                                        evrr evrrVar = evrr.a;
                                                        evuq evuqVar = evuq.a;
                                                        optional5 = optional4;
                                                        try {
                                                            eyrzVar = (eyrz) evsn.parseFrom(eyrz.a, evqsVar2, evrr.a);
                                                            dvqaVar = ((dvop) dviqVarC2).b;
                                                            int i = elcz.a;
                                                            cA = (char) elcx.a.c(dvhq.a(str92), StandardCharsets.UTF_8).a();
                                                        } catch (evtj e2) {
                                                            e = e2;
                                                            j3 = j72;
                                                            dvhv.d("TyMsgClient", "Unable to parse System Value", e);
                                                            ejwiVarJ = ejud.a;
                                                            String str102 = (String) ejwiVarJ.e("");
                                                            final dvop dvopVar2 = (dvop) ((dvhb) fcsuVar22.b()).c();
                                                            ejwiVarA = dvopVar2.b.a(dwjeVar, strJ);
                                                            if (ejwiVarA.g()) {
                                                            }
                                                            final dwpx dwpxVar2 = dwnaVar.a;
                                                            j4 = j82;
                                                            final boolean zC2 = fbel.c();
                                                            if (fbfm.a.get().q()) {
                                                            }
                                                            eymbVarA = cdpw.a(intent4);
                                                            if (eymbVarA != null) {
                                                            }
                                                            str3 = str102;
                                                            optionalEmpty2 = optional3;
                                                            optionalEmpty3 = optionalOfNullable;
                                                            optionalEmpty = optional5;
                                                            j5 = j3;
                                                            r10 = dwpxVar2;
                                                            r10.getClass();
                                                            if (dwjeVar.c().g().contains(r10.a())) {
                                                            }
                                                            return bool;
                                                        }
                                                    } catch (evtj e3) {
                                                        e = e3;
                                                        optional5 = optional4;
                                                    }
                                                    if (cA == 0) {
                                                        dvyx dvyxVar = ((dwdo) dvqaVar).c;
                                                        dwhp dwhpVarR = dwhq.r();
                                                        dwhpVarR.g(10035);
                                                        dvyxVar.b(dwhpVarR.a());
                                                        ejwiVarJ = ejud.a;
                                                    } else {
                                                        j3 = j72;
                                                        if ((eyrzVar.b & 65535) == cA) {
                                                            ejwiVarJ = ejwi.j(eyrzVar.c);
                                                        } else {
                                                            dvyx dvyxVar2 = ((dwdo) dvqaVar).c;
                                                            dwhp dwhpVarR2 = dwhq.r();
                                                            dwhpVarR2.g(10036);
                                                            dvyxVar2.b(dwhpVarR2.a());
                                                            ejwiVarJ = ejud.a;
                                                        }
                                                        String str1022 = (String) ejwiVarJ.e("");
                                                        final dvop dvopVar22 = (dvop) ((dvhb) fcsuVar22.b()).c();
                                                        ejwiVarA = dvopVar22.b.a(dwjeVar, strJ);
                                                        if (ejwiVarA.g()) {
                                                            eosc eoscVar = dvopVar22.c;
                                                            eoscVar.submit(new Runnable() { // from class: dvmq
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    dvop dvopVar3 = dvopVar22;
                                                                    dwje dwjeVar2 = dwjeVar;
                                                                    dwws dwwsVarL = dvopVar3.l(dwjeVar2);
                                                                    ejwi ejwiVar = ejwiVarA;
                                                                    boolean zAf = dwwsVarL.af(((dwna) ejwiVar.c()).a, ((dwna) ejwiVar.c()).n);
                                                                    dvhv.a("LiMsgController", a.r(zAf, "saveConversationContext: "));
                                                                    if (zAf) {
                                                                        synchronized (dvopVar3) {
                                                                            if (dvopVar3.r != null) {
                                                                                dvopVar3.r.put(Pair.create(dwjeVar2, ((dwna) ejwiVar.c()).a), new dwxe(ejwiVar.c()));
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            });
                                                            if (fbel.c()) {
                                                                eoscVar.submit(new Runnable() { // from class: dvms
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        ejwi ejwiVar = ejwiVarA;
                                                                        dvop dvopVar3 = dvopVar22;
                                                                        synchronized (dvopVar3) {
                                                                            dvopVar3.s.put(((dwna) ejwiVar.c()).a, ((dwna) ejwiVar.c()).i);
                                                                        }
                                                                    }
                                                                });
                                                            }
                                                        }
                                                        final dwpx dwpxVar22 = dwnaVar.a;
                                                        j4 = j82;
                                                        final boolean zC22 = fbel.c();
                                                        if (fbfm.a.get().q()) {
                                                            dvhv.a("LiMsgController", "Entering production code path.");
                                                            ListenableFuture[] listenableFutureArr = new ListenableFuture[1];
                                                            listenableFutureArr[c3] = eooq.g(dvopVar22.p(dwjeVar, dwpxVar22), new eooz() { // from class: dvmt
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.eooz
                                                                public final ListenableFuture a(Object obj4) {
                                                                    final dwpx dwpxVar3 = dwpxVar22;
                                                                    final String str11 = strJ;
                                                                    final dvop dvopVar3 = dvopVar22;
                                                                    final Boolean bool2 = (Boolean) obj4;
                                                                    final boolean z = zC22;
                                                                    final dwje dwjeVar2 = dwjeVar;
                                                                    return eooq.g(dvopVar3.o(dwjeVar2, dwpxVar3), new eooz() { // from class: dvnd
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.eooz
                                                                        public final ListenableFuture a(Object obj5) {
                                                                            String str12 = str11;
                                                                            dwpo dwpoVar = (dwpo) obj5;
                                                                            evqs evqsVarN = dwpoVar == null ? evqs.b : dwpoVar.n();
                                                                            boolean zBooleanValue2 = bool2.booleanValue();
                                                                            dvxe dvxeVarC = dvxf.c();
                                                                            ((dvxa) dvxeVarC).a = "send conversation opened intent";
                                                                            dvxeVarC.b(dvxj.g);
                                                                            dvxf dvxfVarA = dvxeVarC.a();
                                                                            List arrayList = new ArrayList();
                                                                            try {
                                                                                eyrx eyrxVarE = dwdo.e(str12);
                                                                                if ((eyrxVarE.b & 2) != 0) {
                                                                                    eypl eyplVar3 = eyrxVarE.e;
                                                                                    if (eyplVar3 == null) {
                                                                                        eyplVar3 = eypl.a;
                                                                                    }
                                                                                    arrayList = eyplVar3.b;
                                                                                }
                                                                            } catch (evtj e4) {
                                                                                dvhv.d("TyMsgClient", "Unable to parse intent args", e4);
                                                                            }
                                                                            List list = arrayList;
                                                                            dvop dvopVar4 = dvopVar3;
                                                                            boolean z2 = z;
                                                                            dwpx dwpxVar4 = dwpxVar3;
                                                                            dwje dwjeVar3 = dwjeVar2;
                                                                            eypt eyptVarD = dwdo.d(dwpxVar4);
                                                                            UUID uuidRandomUUID = UUID.randomUUID();
                                                                            dwdo dwdoVar = (dwdo) dvopVar4.b;
                                                                            dwfe dwfeVar = new dwfe(dwdoVar.b, dwjeVar3, dwpxVar4, evqsVarN, str12, zBooleanValue2, z2, eyptVarD, list);
                                                                            dwhp dwhpVarR3 = dwhq.r();
                                                                            dwhpVarR3.n(dwjeVar3.c().f());
                                                                            dwhpVarR3.o(dwjeVar3.d().E());
                                                                            dwhpVarR3.p(dwfeVar.a);
                                                                            dwhpVarR3.d(dwpxVar4);
                                                                            dwhpVarR3.h(ekgb.n(list));
                                                                            dvyx dvyxVar3 = dwdoVar.c;
                                                                            dwhpVarR3.g(18);
                                                                            dvyxVar3.b(dwhpVarR3.a());
                                                                            dwcm dwcmVar = dwdoVar.a;
                                                                            ListenableFuture listenableFutureB = dwcmVar.b(uuidRandomUUID, dwfeVar, dwcmVar.d.b(), dwjeVar3, dvxfVarA, true);
                                                                            eork.r(listenableFutureB, new dwdm(dwdoVar, dwhpVarR3), eoqg.a);
                                                                            return listenableFutureB;
                                                                        }
                                                                    }, dvopVar3.c);
                                                                }
                                                            }, dvopVar22.c);
                                                            eork.d(listenableFutureArr).a(new Callable() { // from class: dvng
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.concurrent.Callable
                                                                public final Object call() {
                                                                    dwpx dwpxVar3 = dwpxVar22;
                                                                    if (dwpxVar3.e() != dwpu.ONE_TO_ONE) {
                                                                        return null;
                                                                    }
                                                                    dwje dwjeVar2 = dwjeVar;
                                                                    dvip dvipVar = dvopVar22.n;
                                                                    dwpk dwpkVarC = dwpxVar3.c();
                                                                    dvhv.a("LitContactCtrlr", "getContactAndForceSync called");
                                                                    ((dvli) dvipVar).e(dwjeVar2, dwpkVarC, ejwr.ALWAYS_TRUE).g();
                                                                    return null;
                                                                }
                                                            }, eoqg.a);
                                                        } else {
                                                            dvhv.a("LiMsgController", " Entering testing code path.");
                                                            eooq.f(dvopVar22.p(dwjeVar, dwpxVar22), new ejvr() { // from class: dvnf
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.ejvr
                                                                public final Object apply(Object obj4) {
                                                                    String str11 = "intent: " + strJ + ", isEmptyDeviceConversation: " + ((Boolean) obj4).toString() + ", enableLighterIntentWelcomeMessage: false";
                                                                    dwqk dwqkVarT = dwqw.t();
                                                                    dwqkVarT.j("messageID");
                                                                    dwnp dwnpVar = (dwnp) dwqkVarT;
                                                                    dwnpVar.e = 2;
                                                                    dwqkVarT.k(dwqq.OUTGOING_SENT);
                                                                    dwpx dwpxVar3 = dwpxVar22;
                                                                    dwqkVarT.e(dwpxVar3);
                                                                    dwnpVar.a = dwpxVar3.a();
                                                                    dwqkVarT.u(str11);
                                                                    dwqkVarT.f("");
                                                                    dwqkVarT.o("");
                                                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                                    dvhn.a();
                                                                    dwqkVarT.n(timeUnit.toMicros(System.currentTimeMillis()));
                                                                    dwqkVarT.l(new HashMap());
                                                                    dwqkVarT.c(192);
                                                                    dwqkVarT.r();
                                                                    dwqkVarT.h(dwqv.DEFAULT_RENDERING_TYPE.f);
                                                                    dvopVar22.l(dwjeVar).V(dwqkVarT.a());
                                                                    return null;
                                                                }
                                                            }, dvopVar22.c);
                                                        }
                                                        eymbVarA = cdpw.a(intent4);
                                                        if (eymbVarA != null && (str4 = (String) DesugarCollections.unmodifiableMap(eymbVarA.e).get("preselected_suggestion")) != null) {
                                                            try {
                                                                str6 = ((eyrr) evsn.parseFrom(eyrr.a, Base64.decode(str4, 10), evrr.a())).b;
                                                            } catch (evtj e4) {
                                                                cdpw.a.o("InvalidProtocolBufferException in EntryPointConversationStarter.", e4);
                                                            }
                                                        }
                                                        str3 = str1022;
                                                        optionalEmpty2 = optional3;
                                                        optionalEmpty3 = optionalOfNullable;
                                                        optionalEmpty = optional5;
                                                        j5 = j3;
                                                        r10 = dwpxVar22;
                                                    }
                                                }
                                                j3 = j72;
                                                String str10222 = (String) ejwiVarJ.e("");
                                                final dvop dvopVar222 = (dvop) ((dvhb) fcsuVar22.b()).c();
                                                ejwiVarA = dvopVar222.b.a(dwjeVar, strJ);
                                                if (ejwiVarA.g()) {
                                                }
                                                final dwpx dwpxVar222 = dwnaVar.a;
                                                j4 = j82;
                                                final boolean zC222 = fbel.c();
                                                if (fbfm.a.get().q()) {
                                                }
                                                eymbVarA = cdpw.a(intent4);
                                                if (eymbVarA != null) {
                                                    str6 = ((eyrr) evsn.parseFrom(eyrr.a, Base64.decode(str4, 10), evrr.a())).b;
                                                }
                                                str3 = str10222;
                                                optionalEmpty2 = optional3;
                                                optionalEmpty3 = optionalOfNullable;
                                                optionalEmpty = optional5;
                                                j5 = j3;
                                                r10 = dwpxVar222;
                                            }
                                        }
                                        j5 = 0;
                                        j4 = 0;
                                        r10 = th2;
                                    } else {
                                        if (c2 == 1) {
                                            throw new IllegalStateException("Tried to process notification intent but LighterNotifications didn't exist");
                                        }
                                        bool = true;
                                        str3 = "";
                                        j5 = 0;
                                        j4 = 0;
                                        r10 = 0;
                                        th = null;
                                    }
                                    r10.getClass();
                                    if (dwjeVar.c().g().contains(r10.a())) {
                                        int i2 = afeiVar3.l;
                                        int i3 = i2 - 1;
                                        if (i2 == 0) {
                                            throw th;
                                        }
                                        efwo efwoVar3 = efwoVar2;
                                        LaunchLighterConversationActivity launchLighterConversationActivity2 = afeiVar3.c;
                                        Optional optional7 = optionalEmpty3;
                                        final Intent intentPutExtra = new Intent(launchLighterConversationActivity2, (Class<?>) LighterConversationActivity.class).putExtra("account_context", (Serializable) dwjeVar).putExtra("account_id", efwoVar3).putExtra("conversation_draft_message", str6).putExtra("conversation_id", r10).putExtra("entry_point", i3).putExtra("lighter_entry_point_id", j5).putExtra("lighter_entry_point_tracking_id", j4).putExtra("lighter_entry_point_tracking_event_id", str3);
                                        if (((Boolean) afeiVar3.i.b()).booleanValue()) {
                                            optionalEmpty.ifPresent(new Consumer() { // from class: afea
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj4) {
                                                    intentPutExtra.putExtra("smart_context_image_url", (String) obj4);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                            optionalEmpty2.ifPresent(new Consumer() { // from class: afeb
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj4) {
                                                    intentPutExtra.putExtra("smart_context_sub_title", (String) obj4);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                            optional7.ifPresent(new Consumer() { // from class: afec
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj4) {
                                                    intentPutExtra.putExtra("smart_context_title", (String) obj4);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                        }
                                        eiid.o(launchLighterConversationActivity2, intentPutExtra);
                                        afei.b.m("started lighter conversation ativity.");
                                        launchLighterConversationActivity2.finish();
                                    } else {
                                        ecem.e(new Runnable() { // from class: afeg
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                LaunchLighterConversationActivity launchLighterConversationActivity3 = afeiVar3.c;
                                                Toast.makeText(launchLighterConversationActivity3, launchLighterConversationActivity3.getString(R.string.lighter_conversation_unavailable_description), 1).show();
                                                launchLighterConversationActivity3.finish();
                                            }
                                        });
                                    }
                                    return bool;
                                }
                            }, (Executor) afeiVar2.g.b());
                        }
                    }, (Executor) fcsuVar.b());
                }
            }, (Executor) this.g.b()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efzm
    public final void c(efyg efygVar) {
        if (!(efygVar instanceof efyn)) {
            throw new IllegalStateException("Failed to get valid account.", efygVar);
        }
        this.k = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str) {
        this.c.getIntent().putExtra("LAUNCH_CONTEXT", str);
        ecem.e(eiid.k(new Runnable() { // from class: afed
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                afei afeiVar = this.a;
                if (((lvn) afeiVar.c.P()).c == lvb.a) {
                    afei.b.r("activity was destroyed after posting on UI thread.");
                } else {
                    afeiVar.f();
                }
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        b.m("Launching Lighter ExpressSignIn via switchAccountWithSelectors");
        this.o.d(ekgb.r(acbm.class));
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.efzm
    public final /* synthetic */ void d() {
    }
}
