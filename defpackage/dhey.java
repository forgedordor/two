package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.Optional;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* compiled from: PG */
@Deprecated
/* loaded from: classes4.dex */
public final class dhey extends dheg implements dher, dheo {
    public static final dhip a = new dhip("(Sim)");
    SubscriptionManager.OnSubscriptionsChangedListener c;
    volatile Handler d;
    HandlerThread e;
    public final dhem f;
    public final dhep g;
    public final Context h;
    public final fcsu i;
    private final dhet m;
    private final dhes n;
    private final dhhc o;
    private final Executor p;
    private final dhkh q;
    private final SparseArray j = new SparseArray();
    public int b = 1;
    private int k = -1;
    private int l = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhey(Context context, dhhc dhhcVar, dhep dhepVar, dhet dhetVar, dhes dhesVar, dhem dhemVar, fcsu fcsuVar, Executor executor) {
        this.h = context;
        this.o = dhhcVar;
        this.g = dhepVar;
        this.m = dhetVar;
        this.n = dhesVar;
        this.f = dhemVar;
        this.p = new eoss(executor);
        this.i = fcsuVar;
        this.q = new dhkh(fcsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int B(Context context) {
        return dhks.b(context).a.getActiveSubscriptionInfoCountMax();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final String C(Context context, int i) {
        dhkv dhkvVarG = G(context, i);
        String strI = dhkvVarG == null ? "" : dhkvVarG.i();
        return TextUtils.isEmpty(strI) ? "" : strI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final String D(Context context, int i) {
        dhkv dhkvVarG = G(context, i);
        String strN = dhkvVarG == null ? "" : dhkvVarG.n();
        if (TextUtils.isEmpty(strN)) {
            throw new IllegalStateException("SIM card is not available");
        }
        return strN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static final void E(Context context, ewkl ewklVar) {
        Intent intentA = dhet.a(ewklVar);
        String action = intentA.getAction();
        if (action != null && action.equals("com.google.android.ims.SIM_LOADED")) {
            dhja.l(a, "Handling SIM_LOADED in PhoneSimsStateUpdater.", new Object[0]);
        } else {
            dhja.l(a, "Broadcasting %s", intentA.toString());
            lzx.a(context).b(intentA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized dhex F(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            dhex dhexVar = (dhex) this.j.get(i2);
            if (dhexVar != null && dhexVar.b == i) {
                return dhexVar;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dhkv G(Context context, int i) {
        return dhkv.g(context).f(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Optional H(String str) {
        return !TextUtils.isEmpty(str) ? Optional.of(this.o.b(str)) : Optional.empty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void I(String str) {
        try {
            Optional optionalH = H(str);
            if (optionalH.isPresent()) {
                dhja.l(a, "Caching isFiDevice for iccid: %s", dhiz.SIM_ICCID.c(optionalH.get()));
                this.o.e((String) optionalH.get());
            }
        } catch (dhhd e) {
            dhja.t(e, a, "exception when try to set isFiDeviceToIccid", new Object[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void J(Context context, int i) {
        dhes dhesVar = this.n;
        dbho dbhoVar = dhesVar.e;
        String strC = C(context, i);
        dbhoVar.e(strC);
        String strS = s(context, strC, i);
        dhesVar.f.e(strS);
        dhip dhipVar = a;
        dhiz dhizVar = dhiz.PHONE_NUMBER;
        dhja.d(dhipVar, "Updated raw MSISDN:%s, formatted MSISDN:%s in SimPreferences", dhizVar.c(strC), dhizVar.c(strS));
        if (!dhka.f(context)) {
            dhja.l(dhipVar, "Skipping writing to Msisdn because this is not main bugle process.", new Object[0]);
            return;
        }
        ecem.b();
        try {
            this.o.j("currentActiveMsisdn", strS, "RcsApplicationData");
            dhja.d(dhipVar, "Updated formatted MSISDN:%s in BugleSharedPreferences", dhizVar.c(strS));
        } catch (dhhd e) {
            dhja.j(e, a, "Failed to update from bugleSharedPreferences", new Object[0]);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String K(Context context, int i) throws dhke, NoSuchMethodException, SecurityException {
        String strM;
        int iB = B(context);
        if (iB <= 1 || i < 0) {
            dhja.d(a, "Don't use sub id to get mcc/mnc: slot_num=%d; sub_id=%d;", Integer.valueOf(iB), Integer.valueOf(i));
            strM = dhkv.g(context).m();
        } else {
            dhja.d(a, "Use sub id %d to get mcc/mnc", Integer.valueOf(i));
            if (craf.b) {
                dhkv dhkvVarG = G(context, i);
                strM = dhkvVarG == null ? "" : dhkvVarG.m();
            } else {
                try {
                    try {
                        TelephonyManager telephonyManager = dhkv.g(context).a;
                        Method declaredMethod = telephonyManager.getClass().getDeclaredMethod("getSimOperator", Integer.TYPE);
                        declaredMethod.setAccessible(true);
                        strM = (String) String.class.cast(declaredMethod.invoke(telephonyManager, Integer.valueOf(i)));
                    } catch (Exception e) {
                        throw new dhke(a.a("getSimOperator", "Invoking ", " failed"), e);
                    }
                } catch (dhke e2) {
                    dhja.j(e2, a, "Failed to get sim operator from telephony for sub id %d", Integer.valueOf(i));
                }
            }
        }
        return TextUtils.isEmpty(strM) ? "" : strM;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static IntentFilter q() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ims.SIM_LOADED");
        intentFilter.addAction("com.google.android.ims.SIM_ABSENT");
        return intentFilter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized boolean A(Context context, String str) {
        ewkl ewklVarC = this.m.c();
        if (this.k == b(context) && ewklVarC != null) {
            int iA = ewry.a(ewklVarC.c);
            if (iA == 0) {
                iA = 1;
            }
            if (iA == ("LOADED".equals(str) ? 2 : "ABSENT".equals(str) ? 3 : 1)) {
                if (B(context) > 1) {
                    return this.l == a(context);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final int a(Context context) {
        dhks.b(context);
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final int b(Context context) {
        dhks.b(context);
        return SubscriptionManager.getDefaultSubscriptionId();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dheg
    public final /* bridge */ /* synthetic */ void c(Context context, Intent intent) {
        dhja.l(a, "Unexpected action: %s", intent.getAction());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dheg
    protected final Executor d() {
        return this.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dheg
    public final boolean e(Context context, Intent intent) {
        if ("android.intent.action.SIM_STATE_CHANGED".equals(intent.getAction()) || "android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED".equals(intent.getAction()) || "android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED".equals(intent.getAction())) {
            dhja.d(a, "Received intent %s", intent.getAction());
            return true;
        }
        dhja.r(a, "Unexpected action: %s", intent.getAction());
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final int f() {
        return this.n.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final synchronized int g() {
        return this.n.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final Optional h(int i) {
        String str;
        dhex dhexVarF = F(i);
        return (dhexVarF == null || (str = dhexVarF.e) == null) ? Optional.empty() : Optional.of(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final String i() {
        String strH;
        synchronized (this) {
            dhes dhesVar = this.n;
            strH = dhesVar.h();
            if (dhim.d(strH) && dhesVar.t()) {
                try {
                    Context context = this.h;
                    int iG = g();
                    if (p(context)) {
                        J(context, iG);
                    }
                    strH = dhesVar.h();
                } catch (dhkf unused) {
                    dhja.h(a, "Exception updating MSISDN", new Object[0]);
                }
                dhja.d(a, "Formatted MSISDN: %s", dhiz.PHONE_NUMBER.c(strH));
            } else {
                dhja.d(a, "Formatted MSISDN: %s", dhiz.PHONE_NUMBER.c(strH));
            }
        }
        return strH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final String j() {
        return this.n.j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final synchronized void k(PrintWriter printWriter) {
        printWriter.println("- SimStateTracker -");
        printWriter.println("  default subId: " + this.k);
        dhes dhesVar = this.n;
        printWriter.println("  stored subId: " + dhesVar.b());
        printWriter.println("  stored slotIndex: " + dhesVar.a());
        printWriter.println("  stored SIM ID: ".concat(String.valueOf(dhiz.SIM_ID.c(dhesVar.l()))));
        printWriter.println("  stored IMSI: ".concat(String.valueOf(dhiz.IMSI.c(dhesVar.j()))));
        printWriter.println("  stored raw MSISDN: ".concat(String.valueOf(dhiz.PHONE_NUMBER.c(dhesVar.k()))));
        printWriter.println("  stored SIM operator: ".concat(String.valueOf(dhesVar.m())));
        printWriter.println("  stored GID1: ".concat(String.valueOf(dhesVar.i())));
        printWriter.println("  isFiDevice: " + dhesVar.t());
        printWriter.println("  # of SIM slot: " + this.b);
        for (int i = 0; i < this.b; i++) {
            printWriter.printf("  SIM slot#%d : %s\n", Integer.valueOf(i), this.j.get(i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final void l(int i) {
        String str;
        int i2;
        Context context = this.h;
        x(context);
        v();
        dhip dhipVar = a;
        dhja.d(dhipVar, "DefaultSubId=%d", Integer.valueOf(b(context)));
        if (!z()) {
            dhja.d(dhipVar, "SIM subscription update is not finished.", new Object[0]);
            return;
        }
        dhex dhexVarR = r(context);
        if (dhexVarR == null) {
            dhja.r(dhipVar, "Default SIM info not updated.", new Object[0]);
            i2 = -1;
            str = "ABSENT";
        } else {
            str = dhexVarR.f;
            i2 = dhexVarR.b;
        }
        dhja.l(dhipVar, "Processing an intent", new Object[0]);
        w(context, str, i2, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final synchronized void m() {
        if (this.d == null) {
            HandlerThread handlerThread = new HandlerThread("SimStateTrackerHandler");
            this.e = handlerThread;
            dqli.a(handlerThread);
            this.e.start();
            this.d = new Handler(this.e.getLooper());
        }
        dhep dhepVar = this.g;
        if (dhepVar != null) {
            Context context = this.h;
            Handler handler = this.d;
            handler.getClass();
            dhepVar.a(context, this, handler);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED");
        Context context2 = this.h;
        context2.registerReceiver(this, intentFilter);
        dhip dhipVar = a;
        dhja.d(dhipVar, "Registered sim events broadcast receiver", new Object[0]);
        Handler handler2 = this.d;
        handler2.getClass();
        handler2.post(new Runnable() { // from class: dheu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dhey dheyVar = this.a;
                dhew dhewVar = new dhew(dheyVar);
                try {
                    dhks.b(dheyVar.h).f(dhewVar);
                    dheyVar.c = dhewVar;
                    dhja.d(dhey.a, "SubscriptionsChangedListener is added.", new Object[0]);
                } catch (dhkf e) {
                    dhja.j(e, dhey.a, "Failed to add onSubscriptionsChangedListener.", new Object[0]);
                }
            }
        });
        dhja.d(dhipVar, "Number of SIM slot: %d", Integer.valueOf(B(context2)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final void n(String str, String str2) throws dhhd {
        this.o.j("msisdn_for_iccid_".concat(str), str2, "bugle");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final synchronized void o() {
        try {
            this.h.unregisterReceiver(this);
        } catch (IllegalArgumentException e) {
            dhja.j(e, a, "Failed to unregister intent receiver.", new Object[0]);
        }
        HandlerThread handlerThread = this.e;
        if (handlerThread != null) {
            handlerThread.quit();
            this.e = null;
            this.d = null;
        }
        SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener = this.c;
        if (onSubscriptionsChangedListener != null) {
            this.c = null;
            try {
                try {
                    dhks.b(this.h).a.removeOnSubscriptionsChangedListener(onSubscriptionsChangedListener);
                    dhja.d(a, "SubscriptionsChangedListener is removed.", new Object[0]);
                } catch (SecurityException e2) {
                    throw new dhkf("READ_PHONE_STATE permission is missing.", e2);
                }
            } catch (Exception e3) {
                dhja.j(e3, a, "Failed to remove onSubscriptionsChangedListener.", new Object[0]);
            }
        }
        dhep dhepVar = this.g;
        if (dhepVar != null) {
            dhepVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dher
    public final boolean p(Context context) {
        dhex dhexVarR = r(context);
        return "LOADED".equals(dhexVarR != null ? dhexVarR.f : "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized dhex r(Context context) {
        if (this.b == 1) {
            return (dhex) this.j.get(0);
        }
        return F(b(context));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final String s(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        dhkv dhkvVarG = G(context, i);
        String strD = dhkvVarG == null ? "" : ejuf.d(dhkvVarG.l());
        if (((ephj) this.i.b()).h(str, strD)) {
            return ejwk.b(this.q.a(str, strD));
        }
        dhja.r(a, "line1number from telephony is invalid! (%s) %s", strD, dhiz.PHONE_NUMBER.c(str));
        return "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized List t() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.j;
            if (i < sparseArray.size()) {
                dhex dhexVar = (dhex) sparseArray.valueAt(i);
                if (dhexVar != null) {
                    arrayList.add(dhexVar);
                }
                i++;
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized void u(ewkl ewklVar) {
        ewkl ewklVar2;
        try {
            Context context = this.h;
            dhks.b(context);
            int defaultVoiceSubscriptionId = SubscriptionManager.getDefaultVoiceSubscriptionId();
            dhks.b(context);
            int defaultSmsSubscriptionId = SubscriptionManager.getDefaultSmsSubscriptionId();
            int iA = a(context);
            ewkk ewkkVar = (ewkk) ewklVar.toBuilder();
            for (dhex dhexVar : t()) {
                if (dhexVar != null && "LOADED".equals(dhexVar.f)) {
                    int i = dhexVar.b;
                    SubscriptionInfo subscriptionInfoA = dhks.b(context).a(i);
                    String number = subscriptionInfoA != null ? subscriptionInfoA.getNumber() : "";
                    ewkh ewkhVar = (ewkh) ewki.a.createBuilder();
                    boolean z = i == defaultVoiceSubscriptionId;
                    ewkhVar.copyOnWrite();
                    ewki ewkiVar = (ewki) ewkhVar.instance;
                    ewkiVar.b |= 1;
                    ewkiVar.c = z;
                    boolean z2 = i == defaultSmsSubscriptionId;
                    ewkhVar.copyOnWrite();
                    ewki ewkiVar2 = (ewki) ewkhVar.instance;
                    ewkiVar2.b |= 2;
                    ewkiVar2.d = z2;
                    boolean z3 = i == iA;
                    ewkhVar.copyOnWrite();
                    ewki ewkiVar3 = (ewki) ewkhVar.instance;
                    ewkiVar3.b |= 4;
                    ewkiVar3.e = z3;
                    ewki ewkiVar4 = (ewki) ewkhVar.build();
                    ewkf ewkfVar = (ewkf) ewkj.a.createBuilder();
                    ewkfVar.copyOnWrite();
                    ewkj ewkjVar = (ewkj) ewkfVar.instance;
                    ewkjVar.b |= 1;
                    ewkjVar.c = i;
                    int i2 = true != TextUtils.isEmpty(number) ? 2 : 3;
                    ewkfVar.copyOnWrite();
                    ewkj ewkjVar2 = (ewkj) ewkfVar.instance;
                    ewkjVar2.d = i2 - 1;
                    ewkjVar2.b |= 2;
                    ewkfVar.copyOnWrite();
                    ewkj ewkjVar3 = (ewkj) ewkfVar.instance;
                    ewkiVar4.getClass();
                    ewkjVar3.e = ewkiVar4;
                    ewkjVar3.b |= 4;
                    ewkj ewkjVar4 = (ewkj) ewkfVar.build();
                    ewkkVar.copyOnWrite();
                    ewkl ewklVar3 = (ewkl) ewkkVar.instance;
                    ewkjVar4.getClass();
                    evtg evtgVar = ewklVar3.g;
                    if (!evtgVar.c()) {
                        ewklVar3.g = evsn.mutableCopy(evtgVar);
                    }
                    ewklVar3.g.add(ewkjVar4);
                }
            }
            ewklVar2 = (ewkl) ewkkVar.build();
        } catch (dhkf e) {
            dhja.j(e, a, "Attempted to get device SIM configuration without phone permission", new Object[0]);
            ewklVar2 = ewklVar;
        }
        this.f.b(ewklVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void v() {
        for (int i = 0; i < this.b; i++) {
            dhja.d(a, "SIM slot#%d : %s", Integer.valueOf(i), this.j.get(i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(41:24|250|25|26|27|28|246|29|(2:31|32)|58|(3:252|86|(2:88|(1:90)(1:94))(0))(1:95)|96|(31:237|98|(1:100)(1:102)|101|108|(1:110)(2:258|112)|113|(1:115)|116|(6:118|(6:121|(4:123|239|124|127)|128|(6:130|248|131|132|134|267)(1:268)|135|119)|266|136|(5:139|243|140|(3:142|271|166)(6:143|(6:146|(4:148|241|149|(4:151|(1:153)(1:154)|155|(4:276|157|279|277)(5:275|158|(1:160)|161|162))(2:274|163))(1:273)|164|278|277|144)|272|165|270|166)|137)|269)|169|(1:171)|172|(1:174)(1:175)|176|(1:178)|179|(1:181)(1:182)|183|(1:185)|186|(1:188)(1:189)|190|262|191|(1:193)(1:194)|195|(1:197)(2:198|(1:200))|206|(1:208)|209)(1:106)|107|108|(0)(0)|113|(0)|116|(0)|169|(0)|172|(0)(0)|176|(0)|179|(0)(0)|183|(0)|186|(0)(0)|190|262|191|(0)(0)|195|(0)(0)|206|(0)|209) */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0552, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0555, code lost:
    
        defpackage.dhja.t(r0, defpackage.dhey.a, "Exception getting groupIdLevel1", new java.lang.Object[0]);
        r0 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02da A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04ad A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04de A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04fa A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0534 A[Catch: dhkf | SecurityException -> 0x0552, SecurityException -> 0x0554, IllegalStateException -> 0x0639, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0541 A[Catch: dhkf | SecurityException -> 0x0552, SecurityException -> 0x0554, IllegalStateException -> 0x0639, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05e8 A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0141 A[PHI: r9
      0x0141: PHI (r9v8 int) = (r9v1 int), (r9v2 int) binds: [B:62:0x013f, B:280:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0145 A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0208 A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0220 A[Catch: IllegalStateException -> 0x0639, dhkf -> 0x0645, all -> 0x06c4, TryCatch #8 {IllegalStateException -> 0x0639, blocks: (B:13:0x0068, B:20:0x0083, B:22:0x0090, B:25:0x009c, B:29:0x00a8, B:31:0x00b8, B:86:0x01ab, B:88:0x01b5, B:90:0x01d1, B:96:0x0224, B:98:0x0242, B:108:0x0263, B:113:0x02c6, B:116:0x02ce, B:118:0x02da, B:119:0x02f7, B:121:0x02fd, B:124:0x030d, B:127:0x032e, B:126:0x031d, B:128:0x033f, B:131:0x0349, B:134:0x036d, B:133:0x035b, B:136:0x0382, B:137:0x0386, B:139:0x038c, B:140:0x03cf, B:142:0x03d5, B:143:0x03e2, B:144:0x03e6, B:146:0x03ec, B:149:0x03fe, B:151:0x0404, B:153:0x0419, B:155:0x0424, B:157:0x0432, B:158:0x0451, B:160:0x045d, B:161:0x0460, B:168:0x0498, B:169:0x04a5, B:171:0x04ad, B:172:0x04b7, B:176:0x04e4, B:179:0x04ec, B:183:0x04fe, B:186:0x0506, B:190:0x051a, B:191:0x052b, B:195:0x0538, B:206:0x0561, B:208:0x05e8, B:209:0x0602, B:198:0x0541, B:194:0x0534, B:205:0x0555, B:182:0x04fa, B:175:0x04de, B:112:0x02c0, B:211:0x0631, B:212:0x0638, B:102:0x024d, B:105:0x0253, B:94:0x0208, B:95:0x0220, B:93:0x01ff, B:45:0x00f9, B:47:0x010c, B:49:0x0112, B:56:0x0121, B:61:0x0133, B:64:0x0145, B:65:0x0153, B:67:0x0159, B:69:0x0169, B:71:0x0173, B:73:0x0184, B:80:0x0190, B:83:0x019d, B:60:0x012a, B:44:0x00f0, B:19:0x0080, B:16:0x007a), top: B:245:0x0068, outer: #2 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final synchronized void w(Context context, String str, int i, int i2) {
        char c;
        char c2;
        int i3;
        dhkv dhkvVarG;
        int iD;
        boolean z;
        String str2;
        int i4;
        String strS;
        Optional optionalH;
        String strL;
        int i5;
        int iD2;
        dhkv dhkvVarG2;
        String subscriberId;
        String simOperatorName;
        String strK;
        String strH;
        char c3;
        List listD;
        int i6;
        Optional optionalH2;
        dhip dhipVar = a;
        dhja.d(dhipVar, "mCurrentDefaultSubId=%d defaultSubId=%d simState=%s, currentDefaultDataSubId=%d, defaultDataSubId=%d", Integer.valueOf(this.k), Integer.valueOf(b(context)), str, Integer.valueOf(this.l), Integer.valueOf(a(context)));
        if (A(context, str)) {
            dhja.l(dhipVar, "Ignoring duplicate SIM state: %s", str);
            return;
        }
        if ("LOADED".equals(str)) {
            dhja.l(dhipVar, "SIM state LOADED", new Object[0]);
            if (TextUtils.isEmpty(K(context, i))) {
                dhja.l(dhipVar, "State not valid, ignoring sim state loaded.", new Object[0]);
            } else {
                try {
                    try {
                        ewkk ewkkVar = (ewkk) ewkl.a.createBuilder();
                        dhex dhexVarR = r(context);
                        int i7 = -1;
                        int i8 = dhexVarR == null ? -1 : dhexVarR.b;
                        int i9 = dhexVarR == null ? -1 : dhexVarR.a;
                        String strD = D(context, i8);
                        this.n.c.e(strD);
                        try {
                            optionalH2 = H(strD);
                        } catch (dhhd e) {
                            e = e;
                            c = 4;
                        }
                        if (optionalH2.isPresent()) {
                            c = 4;
                            try {
                                c2 = 5;
                                i3 = 3;
                                try {
                                    if (this.o.k("is_fi_device_".concat((String) optionalH2.get()), false, "bugle")) {
                                        ewkkVar.copyOnWrite();
                                        ewkl ewklVar = (ewkl) ewkkVar.instance;
                                        ewklVar.b |= 256;
                                        ewklVar.h = true;
                                        dhja.d(dhipVar, "IsFiDevice true for iccid %s", dhiz.SIM_ICCID.c(optionalH2.get()));
                                        z = true;
                                    }
                                } catch (dhhd e2) {
                                    e = e2;
                                    dhja.t(e, a, "exception when try to get isFiDeviceForIccid, fall back to legacy fi detection", new Object[0]);
                                    ewkkVar.copyOnWrite();
                                    ewkl ewklVar2 = (ewkl) ewkkVar.instance;
                                    ewklVar2.b |= 256;
                                    ewklVar2.h = false;
                                    if (Build.VERSION.SDK_INT >= 28) {
                                    }
                                    str2 = (String) dfbu.i.a();
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    this.k = b(context);
                                    this.l = a(context);
                                }
                            } catch (dhhd e3) {
                                e = e3;
                                c2 = 5;
                                i3 = 3;
                                dhja.t(e, a, "exception when try to get isFiDeviceForIccid, fall back to legacy fi detection", new Object[0]);
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar22 = (ewkl) ewkkVar.instance;
                                ewklVar22.b |= 256;
                                ewklVar22.h = false;
                                if (Build.VERSION.SDK_INT >= 28) {
                                }
                                str2 = (String) dfbu.i.a();
                                if (TextUtils.isEmpty(str2)) {
                                }
                                this.k = b(context);
                                this.l = a(context);
                            }
                            i4 = -1;
                            if (z) {
                                strS = D(context, i8);
                            } else {
                                try {
                                    optionalH = H(strD);
                                } catch (dhhd e4) {
                                    dhja.t(e4, a, "exception when try to get msisdn for iccid, fall back to telephony manager", new Object[0]);
                                }
                                if (optionalH.isPresent()) {
                                    strS = this.o.h("msisdn_for_iccid_".concat((String) optionalH.get()), "", "bugle");
                                    if (TextUtils.isEmpty(strS)) {
                                        ewkkVar.copyOnWrite();
                                        ewkl ewklVar3 = (ewkl) ewkkVar.instance;
                                        ewklVar3.b |= 512;
                                        ewklVar3.i = false;
                                        strS = s(context, C(context, i8), i8);
                                    } else {
                                        dhja.l(a, "get msisdn %s for fi from iccid %s", dhiz.PHONE_NUMBER.c(strS), dhiz.SIM_ICCID.c(optionalH.get()));
                                        ewkkVar.copyOnWrite();
                                        ewkl ewklVar4 = (ewkl) ewkkVar.instance;
                                        ewklVar4.b |= 512;
                                        ewklVar4.i = true;
                                    }
                                }
                            }
                            strL = this.n.l();
                            boolean z2 = !dhim.a(strS, strL);
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar5 = (ewkl) ewkkVar.instance;
                            ewklVar5.b |= 2;
                            ewklVar5.d = z2;
                            if (craf.b) {
                                i5 = 2;
                            } else {
                                try {
                                    dhkv dhkvVarG3 = G(context, i8);
                                    iD2 = dhkvVarG3 == null ? i4 : dhkvVarG3.d();
                                    i5 = 2;
                                } catch (dhkf e5) {
                                    i5 = 2;
                                    dhja.j(e5, a, "Failed to get sim carrier id from TelephonyManager", new Object[0]);
                                }
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar6 = (ewkl) ewkkVar.instance;
                                ewklVar6.b |= 2048;
                                ewklVar6.j = iD2;
                                dhip dhipVar2 = a;
                                Boolean boolValueOf = Boolean.valueOf(z2);
                                dhiz dhizVar = dhiz.SIM_ID;
                                String strC = dhizVar.c(strS);
                                String strC2 = dhizVar.c(strL);
                                Boolean boolValueOf2 = Boolean.valueOf(z);
                                int i10 = 0;
                                Integer numValueOf = Integer.valueOf(i8);
                                Integer numValueOf2 = Integer.valueOf(i9);
                                char c4 = 6;
                                int i11 = 1;
                                Object[] objArr = new Object[6];
                                objArr[0] = boolValueOf;
                                objArr[1] = strC;
                                objArr[i5] = strC2;
                                objArr[i3] = boolValueOf2;
                                objArr[c] = numValueOf;
                                objArr[c2] = numValueOf2;
                                dhja.l(dhipVar2, "SIM changed: %b. current id: %s; stored id: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr);
                                dhes dhesVar = this.n;
                                dhesVar.b.e(strS);
                                dhesVar.k.e(numValueOf);
                                dhesVar.l.e(numValueOf2);
                                dhkvVarG2 = G(context, i8);
                                if (dhkvVarG2 == null) {
                                    subscriberId = "";
                                } else {
                                    try {
                                        subscriberId = dhkvVarG2.a.getSubscriberId();
                                    } catch (SecurityException e6) {
                                        throw new dhkf("READ_PRIVILEGED_PHONE_STATE permission is missing.", e6);
                                    }
                                }
                                if (TextUtils.isEmpty(subscriberId)) {
                                    subscriberId = "";
                                }
                                dhesVar.d.e(subscriberId);
                                J(context, i8);
                                if (craf.b) {
                                    ekhx ekhxVarO = ekhx.o(this.n.a.a().getAll().keySet());
                                    HashSet<Integer> hashSet = new HashSet();
                                    ekqg ekqgVarListIterator = ekhxVarO.listIterator();
                                    while (ekqgVarListIterator.hasNext()) {
                                        String str3 = (String) ekqgVarListIterator.next();
                                        if (str3.startsWith("raw_msisdn_carrier_id_")) {
                                            try {
                                                hashSet.add(Integer.valueOf(Integer.parseInt(str3.substring(22))));
                                            } catch (NumberFormatException unused) {
                                                dhip dhipVar3 = a;
                                                Object[] objArr2 = new Object[i11];
                                                objArr2[0] = str3.substring(22);
                                                dhja.l(dhipVar3, "Invalid carrierId: %s", objArr2);
                                            }
                                            this.n.p(str3);
                                            dhja.l(a, "Remove %s from pref", str3);
                                        }
                                        if (str3.startsWith("formatted_msisdn_carrier_id_")) {
                                            try {
                                                hashSet.add(Integer.valueOf(Integer.parseInt(str3.substring(28))));
                                            } catch (NumberFormatException unused2) {
                                                dhja.l(a, "Invalid carrierId: %s", str3.substring(28));
                                            }
                                            this.n.p(str3);
                                            dhja.l(a, "Remove %s from pref", str3);
                                        }
                                        i11 = 1;
                                    }
                                    for (Integer num : hashSet) {
                                        int iIntValue = num.intValue();
                                        dhip dhipVar4 = a;
                                        Object[] objArr3 = new Object[1];
                                        objArr3[i10] = num;
                                        dhja.l(dhipVar4, "Update msdisdn for carrierId: %d", objArr3);
                                        Locale locale = Locale.US;
                                        Object[] objArr4 = new Object[i5];
                                        objArr4[i10] = "raw_msisdn_carrier_id_";
                                        objArr4[1] = num;
                                        String str4 = String.format(locale, "%s%d", objArr4);
                                        Locale locale2 = Locale.US;
                                        Object[] objArr5 = new Object[2];
                                        objArr5[i10] = "formatted_msisdn_carrier_id_";
                                        objArr5[1] = num;
                                        String str5 = String.format(locale2, "%s%d", objArr5);
                                        Context context2 = this.h;
                                        try {
                                            listD = dhks.b(context2).d();
                                        } catch (dhkf unused3) {
                                            c3 = c4;
                                        }
                                        if (listD == null) {
                                            dhja.r(dhipVar4, "No active subscription, returning empty", new Object[i10]);
                                            i5 = 2;
                                            i10 = 0;
                                        } else {
                                            Iterator it = listD.iterator();
                                            while (it.hasNext()) {
                                                dhkv dhkvVarG4 = G(context2, ((SubscriptionInfo) it.next()).getSubscriptionId());
                                                if (dhkvVarG4 != null) {
                                                    c3 = c4;
                                                    try {
                                                        if (dhkvVarG4.d() == iIntValue) {
                                                            String strB = ejwk.b(dhkvVarG4.i());
                                                            Integer num2 = num;
                                                            dhes dhesVar2 = this.n;
                                                            dhesVar2.s(str4, strB);
                                                            String strL2 = dhkvVarG4.l();
                                                            if (strL2 != null) {
                                                                i6 = iIntValue;
                                                                strL2 = strL2.toUpperCase(Locale.US);
                                                            } else {
                                                                i6 = iIntValue;
                                                            }
                                                            if (((ephj) this.i.b()).h(strB, strL2)) {
                                                                String strA = this.q.a(strB, strL2);
                                                                if (!TextUtils.isEmpty(strA)) {
                                                                    dhesVar2.s(str5, strA);
                                                                }
                                                                dhiz dhizVar2 = dhiz.PHONE_NUMBER;
                                                                String strC3 = dhizVar2.c(strB);
                                                                String strC4 = dhizVar2.c(strA);
                                                                Object[] objArr6 = new Object[i3];
                                                                objArr6[0] = strC3;
                                                                objArr6[1] = strC4;
                                                                objArr6[2] = num2;
                                                                dhja.l(dhipVar4, "Updated raw MSISDN:%s, formatted MSISDN:%s for carriedId: %d", objArr6);
                                                                c4 = c3;
                                                                num = num2;
                                                                iIntValue = i6;
                                                            } else {
                                                                dhja.r(dhipVar4, "Line1Number from telephony is invalid! (%s) %s", strL2, dhiz.PHONE_NUMBER.c(strB));
                                                                c4 = c3;
                                                                num = num2;
                                                                iIntValue = i6;
                                                            }
                                                        } else {
                                                            c4 = c3;
                                                        }
                                                    } catch (dhkf unused4) {
                                                        dhja.l(a, "No permission to getActiveSubscriptions!", new Object[0]);
                                                        c4 = c3;
                                                        i5 = 2;
                                                        i3 = 3;
                                                        i10 = 0;
                                                    }
                                                }
                                                i3 = 3;
                                            }
                                            i5 = 2;
                                            i3 = 3;
                                            i10 = 0;
                                        }
                                    }
                                }
                                char c5 = c4;
                                if (dhka.f(context)) {
                                    dhja.l(a, "Skipping writing subId because this is main bugle process.", new Object[0]);
                                }
                                String strK2 = K(context, i8);
                                dhes dhesVar3 = this.n;
                                dhesVar3.g.e(strK2);
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar7 = (ewkl) ewkkVar.instance;
                                strK2.getClass();
                                ewklVar7.b |= 8;
                                ewklVar7.f = strK2;
                                dhkv dhkvVarG5 = G(context, i8);
                                simOperatorName = dhkvVarG5 == null ? "" : dhkvVarG5.a.getSimOperatorName();
                                if (TextUtils.isEmpty(simOperatorName)) {
                                    simOperatorName = "";
                                }
                                dhesVar3.h.e(simOperatorName);
                                dhkv dhkvVarG6 = G(context, i8);
                                strK = dhkvVarG6 == null ? "" : dhkvVarG6.k();
                                if (TextUtils.isEmpty(strK)) {
                                    strK = "";
                                }
                                dhesVar3.i.e(strK);
                                dhesVar3.j.e(Boolean.valueOf(z));
                                int i12 = true != z ? 3 : 2;
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar8 = (ewkl) ewkkVar.instance;
                                ewklVar8.e = i12 - 1;
                                ewklVar8.b |= 4;
                                dhkv dhkvVarG7 = G(context, i8);
                                strH = dhkvVarG7 == null ? "" : dhkvVarG7.h();
                                if (TextUtils.isEmpty(strH)) {
                                    strH = "";
                                } else if (strH.toLowerCase(Locale.US).startsWith("ff")) {
                                    strH = "";
                                }
                                dhesVar3.m.e(strH);
                                dhip dhipVar5 = a;
                                dhiz dhizVar3 = dhiz.SIM_ID;
                                dhes dhesVar4 = this.n;
                                String strC5 = dhizVar3.c(dhesVar4.l());
                                String strC6 = dhiz.IMSI.c(dhesVar4.j());
                                dhiz dhizVar4 = dhiz.PHONE_NUMBER;
                                String strC7 = dhizVar4.c(dhesVar4.k());
                                String strC8 = dhizVar4.c(dhesVar4.h());
                                String strC9 = dhiz.SIM_OPERATOR.c(dhesVar4.m());
                                String strC10 = dhiz.SIM_GID.c(dhesVar4.i());
                                Boolean boolValueOf3 = Boolean.valueOf(dhesVar4.t());
                                Integer numValueOf3 = Integer.valueOf(dhesVar4.b());
                                Integer numValueOf4 = Integer.valueOf(dhesVar4.a());
                                Object[] objArr7 = new Object[9];
                                objArr7[0] = strC5;
                                objArr7[1] = strC6;
                                objArr7[2] = strC7;
                                objArr7[3] = strC8;
                                objArr7[c] = strC9;
                                objArr7[c2] = strC10;
                                objArr7[c5] = boolValueOf3;
                                objArr7[7] = numValueOf3;
                                objArr7[8] = numValueOf4;
                                dhja.l(dhipVar5, "Updated SIM info: currentSimId: %s; imsi: %s; rawMsisdn: %s; formattedMsisdn: %s; mccmnc: %s; gid1: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr7);
                                if (TextUtils.isEmpty(strL)) {
                                    dhja.l(dhipVar5, "First update of the SIM info.", new Object[0]);
                                    ewkkVar.copyOnWrite();
                                    ewkl ewklVar9 = (ewkl) ewkkVar.instance;
                                    ewklVar9.b |= 2;
                                    ewklVar9.d = false;
                                }
                                ewkk ewkkVar2 = (ewkk) ((ewkl) ewkkVar.build()).toBuilder();
                                ewkkVar2.copyOnWrite();
                                ewkl ewklVar10 = (ewkl) ewkkVar2.instance;
                                ewklVar10.c = 1;
                                ewklVar10.b |= 1;
                                ewkl ewklVar11 = (ewkl) ewkkVar2.build();
                                u(ewklVar11);
                                this.m.e(ewklVar11);
                                E(context, ewklVar11);
                            }
                            iD2 = i4;
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar62 = (ewkl) ewkkVar.instance;
                            ewklVar62.b |= 2048;
                            ewklVar62.j = iD2;
                            dhip dhipVar22 = a;
                            Boolean boolValueOf4 = Boolean.valueOf(z2);
                            dhiz dhizVar5 = dhiz.SIM_ID;
                            String strC11 = dhizVar5.c(strS);
                            String strC22 = dhizVar5.c(strL);
                            Boolean boolValueOf22 = Boolean.valueOf(z);
                            int i102 = 0;
                            Integer numValueOf5 = Integer.valueOf(i8);
                            Integer numValueOf22 = Integer.valueOf(i9);
                            char c42 = 6;
                            int i112 = 1;
                            Object[] objArr8 = new Object[6];
                            objArr8[0] = boolValueOf4;
                            objArr8[1] = strC11;
                            objArr8[i5] = strC22;
                            objArr8[i3] = boolValueOf22;
                            objArr8[c] = numValueOf5;
                            objArr8[c2] = numValueOf22;
                            dhja.l(dhipVar22, "SIM changed: %b. current id: %s; stored id: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr8);
                            dhes dhesVar5 = this.n;
                            dhesVar5.b.e(strS);
                            dhesVar5.k.e(numValueOf5);
                            dhesVar5.l.e(numValueOf22);
                            dhkvVarG2 = G(context, i8);
                            if (dhkvVarG2 == null) {
                            }
                            if (TextUtils.isEmpty(subscriberId)) {
                            }
                            dhesVar5.d.e(subscriberId);
                            J(context, i8);
                            if (craf.b) {
                            }
                            char c52 = c42;
                            if (dhka.f(context)) {
                            }
                            String strK22 = K(context, i8);
                            dhes dhesVar32 = this.n;
                            dhesVar32.g.e(strK22);
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar72 = (ewkl) ewkkVar.instance;
                            strK22.getClass();
                            ewklVar72.b |= 8;
                            ewklVar72.f = strK22;
                            dhkv dhkvVarG52 = G(context, i8);
                            if (dhkvVarG52 == null) {
                            }
                            if (TextUtils.isEmpty(simOperatorName)) {
                            }
                            dhesVar32.h.e(simOperatorName);
                            dhkv dhkvVarG62 = G(context, i8);
                            if (dhkvVarG62 == null) {
                            }
                            if (TextUtils.isEmpty(strK)) {
                            }
                            dhesVar32.i.e(strK);
                            dhesVar32.j.e(Boolean.valueOf(z));
                            if (true != z) {
                            }
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar82 = (ewkl) ewkkVar.instance;
                            ewklVar82.e = i12 - 1;
                            ewklVar82.b |= 4;
                            dhkv dhkvVarG72 = G(context, i8);
                            if (dhkvVarG72 == null) {
                            }
                            if (TextUtils.isEmpty(strH)) {
                            }
                            dhesVar32.m.e(strH);
                            dhip dhipVar52 = a;
                            dhiz dhizVar32 = dhiz.SIM_ID;
                            dhes dhesVar42 = this.n;
                            String strC52 = dhizVar32.c(dhesVar42.l());
                            String strC62 = dhiz.IMSI.c(dhesVar42.j());
                            dhiz dhizVar42 = dhiz.PHONE_NUMBER;
                            String strC72 = dhizVar42.c(dhesVar42.k());
                            String strC82 = dhizVar42.c(dhesVar42.h());
                            String strC92 = dhiz.SIM_OPERATOR.c(dhesVar42.m());
                            String strC102 = dhiz.SIM_GID.c(dhesVar42.i());
                            Boolean boolValueOf32 = Boolean.valueOf(dhesVar42.t());
                            Integer numValueOf32 = Integer.valueOf(dhesVar42.b());
                            Integer numValueOf42 = Integer.valueOf(dhesVar42.a());
                            Object[] objArr72 = new Object[9];
                            objArr72[0] = strC52;
                            objArr72[1] = strC62;
                            objArr72[2] = strC72;
                            objArr72[3] = strC82;
                            objArr72[c] = strC92;
                            objArr72[c2] = strC102;
                            objArr72[c52] = boolValueOf32;
                            objArr72[7] = numValueOf32;
                            objArr72[8] = numValueOf42;
                            dhja.l(dhipVar52, "Updated SIM info: currentSimId: %s; imsi: %s; rawMsisdn: %s; formattedMsisdn: %s; mccmnc: %s; gid1: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr72);
                            if (TextUtils.isEmpty(strL)) {
                            }
                            ewkk ewkkVar22 = (ewkk) ((ewkl) ewkkVar.build()).toBuilder();
                            ewkkVar22.copyOnWrite();
                            ewkl ewklVar102 = (ewkl) ewkkVar22.instance;
                            ewklVar102.c = 1;
                            ewklVar102.b |= 1;
                            ewkl ewklVar112 = (ewkl) ewkkVar22.build();
                            u(ewklVar112);
                            this.m.e(ewklVar112);
                            E(context, ewklVar112);
                        } else {
                            c = 4;
                            c2 = 5;
                            i3 = 3;
                        }
                        ewkkVar.copyOnWrite();
                        ewkl ewklVar222 = (ewkl) ewkkVar.instance;
                        ewklVar222.b |= 256;
                        ewklVar222.h = false;
                        if (Build.VERSION.SDK_INT >= 28) {
                            try {
                                dhkvVarG = G(context, i8);
                            } catch (dhkf e7) {
                                dhja.j(e7, a, "Failed to get sim carrier id from TelephonyManager", new Object[0]);
                            }
                            if (dhkvVarG != null && (iD = dhkvVarG.d()) != -1) {
                                boolean z3 = iD == 1989;
                                if (z3) {
                                    I(strD);
                                }
                                z = z3;
                                i4 = -1;
                                if (z) {
                                }
                                strL = this.n.l();
                                boolean z22 = !dhim.a(strS, strL);
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar52 = (ewkl) ewkkVar.instance;
                                ewklVar52.b |= 2;
                                ewklVar52.d = z22;
                                if (craf.b) {
                                }
                                iD2 = i4;
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar622 = (ewkl) ewkkVar.instance;
                                ewklVar622.b |= 2048;
                                ewklVar622.j = iD2;
                                dhip dhipVar222 = a;
                                Boolean boolValueOf42 = Boolean.valueOf(z22);
                                dhiz dhizVar52 = dhiz.SIM_ID;
                                String strC112 = dhizVar52.c(strS);
                                String strC222 = dhizVar52.c(strL);
                                Boolean boolValueOf222 = Boolean.valueOf(z);
                                int i1022 = 0;
                                Integer numValueOf52 = Integer.valueOf(i8);
                                Integer numValueOf222 = Integer.valueOf(i9);
                                char c422 = 6;
                                int i1122 = 1;
                                Object[] objArr82 = new Object[6];
                                objArr82[0] = boolValueOf42;
                                objArr82[1] = strC112;
                                objArr82[i5] = strC222;
                                objArr82[i3] = boolValueOf222;
                                objArr82[c] = numValueOf52;
                                objArr82[c2] = numValueOf222;
                                dhja.l(dhipVar222, "SIM changed: %b. current id: %s; stored id: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr82);
                                dhes dhesVar52 = this.n;
                                dhesVar52.b.e(strS);
                                dhesVar52.k.e(numValueOf52);
                                dhesVar52.l.e(numValueOf222);
                                dhkvVarG2 = G(context, i8);
                                if (dhkvVarG2 == null) {
                                }
                                if (TextUtils.isEmpty(subscriberId)) {
                                }
                                dhesVar52.d.e(subscriberId);
                                J(context, i8);
                                if (craf.b) {
                                }
                                char c522 = c422;
                                if (dhka.f(context)) {
                                }
                                String strK222 = K(context, i8);
                                dhes dhesVar322 = this.n;
                                dhesVar322.g.e(strK222);
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar722 = (ewkl) ewkkVar.instance;
                                strK222.getClass();
                                ewklVar722.b |= 8;
                                ewklVar722.f = strK222;
                                dhkv dhkvVarG522 = G(context, i8);
                                if (dhkvVarG522 == null) {
                                }
                                if (TextUtils.isEmpty(simOperatorName)) {
                                }
                                dhesVar322.h.e(simOperatorName);
                                dhkv dhkvVarG622 = G(context, i8);
                                if (dhkvVarG622 == null) {
                                }
                                if (TextUtils.isEmpty(strK)) {
                                }
                                dhesVar322.i.e(strK);
                                dhesVar322.j.e(Boolean.valueOf(z));
                                if (true != z) {
                                }
                                ewkkVar.copyOnWrite();
                                ewkl ewklVar822 = (ewkl) ewkkVar.instance;
                                ewklVar822.e = i12 - 1;
                                ewklVar822.b |= 4;
                                dhkv dhkvVarG722 = G(context, i8);
                                if (dhkvVarG722 == null) {
                                }
                                if (TextUtils.isEmpty(strH)) {
                                }
                                dhesVar322.m.e(strH);
                                dhip dhipVar522 = a;
                                dhiz dhizVar322 = dhiz.SIM_ID;
                                dhes dhesVar422 = this.n;
                                String strC522 = dhizVar322.c(dhesVar422.l());
                                String strC622 = dhiz.IMSI.c(dhesVar422.j());
                                dhiz dhizVar422 = dhiz.PHONE_NUMBER;
                                String strC722 = dhizVar422.c(dhesVar422.k());
                                String strC822 = dhizVar422.c(dhesVar422.h());
                                String strC922 = dhiz.SIM_OPERATOR.c(dhesVar422.m());
                                String strC1022 = dhiz.SIM_GID.c(dhesVar422.i());
                                Boolean boolValueOf322 = Boolean.valueOf(dhesVar422.t());
                                Integer numValueOf322 = Integer.valueOf(dhesVar422.b());
                                Integer numValueOf422 = Integer.valueOf(dhesVar422.a());
                                Object[] objArr722 = new Object[9];
                                objArr722[0] = strC522;
                                objArr722[1] = strC622;
                                objArr722[2] = strC722;
                                objArr722[3] = strC822;
                                objArr722[c] = strC922;
                                objArr722[c2] = strC1022;
                                objArr722[c522] = boolValueOf322;
                                objArr722[7] = numValueOf322;
                                objArr722[8] = numValueOf422;
                                dhja.l(dhipVar522, "Updated SIM info: currentSimId: %s; imsi: %s; rawMsisdn: %s; formattedMsisdn: %s; mccmnc: %s; gid1: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr722);
                                if (TextUtils.isEmpty(strL)) {
                                }
                                ewkk ewkkVar222 = (ewkk) ((ewkl) ewkkVar.build()).toBuilder();
                                ewkkVar222.copyOnWrite();
                                ewkl ewklVar1022 = (ewkl) ewkkVar222.instance;
                                ewklVar1022.c = 1;
                                ewklVar1022.b |= 1;
                                ewkl ewklVar1122 = (ewkl) ewkkVar222.build();
                                u(ewklVar1122);
                                this.m.e(ewklVar1122);
                                E(context, ewklVar1122);
                            }
                        }
                        str2 = (String) dfbu.i.a();
                        if (TextUtils.isEmpty(str2)) {
                            i4 = i7;
                            z = false;
                            if (z) {
                            }
                            strL = this.n.l();
                            boolean z222 = !dhim.a(strS, strL);
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar522 = (ewkl) ewkkVar.instance;
                            ewklVar522.b |= 2;
                            ewklVar522.d = z222;
                            if (craf.b) {
                            }
                            iD2 = i4;
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar6222 = (ewkl) ewkkVar.instance;
                            ewklVar6222.b |= 2048;
                            ewklVar6222.j = iD2;
                            dhip dhipVar2222 = a;
                            Boolean boolValueOf422 = Boolean.valueOf(z222);
                            dhiz dhizVar522 = dhiz.SIM_ID;
                            String strC1122 = dhizVar522.c(strS);
                            String strC2222 = dhizVar522.c(strL);
                            Boolean boolValueOf2222 = Boolean.valueOf(z);
                            int i10222 = 0;
                            Integer numValueOf522 = Integer.valueOf(i8);
                            Integer numValueOf2222 = Integer.valueOf(i9);
                            char c4222 = 6;
                            int i11222 = 1;
                            Object[] objArr822 = new Object[6];
                            objArr822[0] = boolValueOf422;
                            objArr822[1] = strC1122;
                            objArr822[i5] = strC2222;
                            objArr822[i3] = boolValueOf2222;
                            objArr822[c] = numValueOf522;
                            objArr822[c2] = numValueOf2222;
                            dhja.l(dhipVar2222, "SIM changed: %b. current id: %s; stored id: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr822);
                            dhes dhesVar522 = this.n;
                            dhesVar522.b.e(strS);
                            dhesVar522.k.e(numValueOf522);
                            dhesVar522.l.e(numValueOf2222);
                            dhkvVarG2 = G(context, i8);
                            if (dhkvVarG2 == null) {
                            }
                            if (TextUtils.isEmpty(subscriberId)) {
                            }
                            dhesVar522.d.e(subscriberId);
                            J(context, i8);
                            if (craf.b) {
                            }
                            char c5222 = c4222;
                            if (dhka.f(context)) {
                            }
                            String strK2222 = K(context, i8);
                            dhes dhesVar3222 = this.n;
                            dhesVar3222.g.e(strK2222);
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar7222 = (ewkl) ewkkVar.instance;
                            strK2222.getClass();
                            ewklVar7222.b |= 8;
                            ewklVar7222.f = strK2222;
                            dhkv dhkvVarG5222 = G(context, i8);
                            if (dhkvVarG5222 == null) {
                            }
                            if (TextUtils.isEmpty(simOperatorName)) {
                            }
                            dhesVar3222.h.e(simOperatorName);
                            dhkv dhkvVarG6222 = G(context, i8);
                            if (dhkvVarG6222 == null) {
                            }
                            if (TextUtils.isEmpty(strK)) {
                            }
                            dhesVar3222.i.e(strK);
                            dhesVar3222.j.e(Boolean.valueOf(z));
                            if (true != z) {
                            }
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar8222 = (ewkl) ewkkVar.instance;
                            ewklVar8222.e = i12 - 1;
                            ewklVar8222.b |= 4;
                            dhkv dhkvVarG7222 = G(context, i8);
                            if (dhkvVarG7222 == null) {
                            }
                            if (TextUtils.isEmpty(strH)) {
                            }
                            dhesVar3222.m.e(strH);
                            dhip dhipVar5222 = a;
                            dhiz dhizVar3222 = dhiz.SIM_ID;
                            dhes dhesVar4222 = this.n;
                            String strC5222 = dhizVar3222.c(dhesVar4222.l());
                            String strC6222 = dhiz.IMSI.c(dhesVar4222.j());
                            dhiz dhizVar4222 = dhiz.PHONE_NUMBER;
                            String strC7222 = dhizVar4222.c(dhesVar4222.k());
                            String strC8222 = dhizVar4222.c(dhesVar4222.h());
                            String strC9222 = dhiz.SIM_OPERATOR.c(dhesVar4222.m());
                            String strC10222 = dhiz.SIM_GID.c(dhesVar4222.i());
                            Boolean boolValueOf3222 = Boolean.valueOf(dhesVar4222.t());
                            Integer numValueOf3222 = Integer.valueOf(dhesVar4222.b());
                            Integer numValueOf4222 = Integer.valueOf(dhesVar4222.a());
                            Object[] objArr7222 = new Object[9];
                            objArr7222[0] = strC5222;
                            objArr7222[1] = strC6222;
                            objArr7222[2] = strC7222;
                            objArr7222[3] = strC8222;
                            objArr7222[c] = strC9222;
                            objArr7222[c2] = strC10222;
                            objArr7222[c5222] = boolValueOf3222;
                            objArr7222[7] = numValueOf3222;
                            objArr7222[8] = numValueOf4222;
                            dhja.l(dhipVar5222, "Updated SIM info: currentSimId: %s; imsi: %s; rawMsisdn: %s; formattedMsisdn: %s; mccmnc: %s; gid1: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr7222);
                            if (TextUtils.isEmpty(strL)) {
                            }
                            ewkk ewkkVar2222 = (ewkk) ((ewkl) ewkkVar.build()).toBuilder();
                            ewkkVar2222.copyOnWrite();
                            ewkl ewklVar10222 = (ewkl) ewkkVar2222.instance;
                            ewklVar10222.c = 1;
                            ewklVar10222.b |= 1;
                            ewkl ewklVar11222 = (ewkl) ewkkVar2222.build();
                            u(ewklVar11222);
                            this.m.e(ewklVar11222);
                            E(context, ewklVar11222);
                        } else {
                            Iterator it2 = ejxk.b(',').g(str2).iterator();
                            while (it2.hasNext()) {
                                String strTrim = ((String) it2.next()).trim();
                                if (!TextUtils.isEmpty(strTrim)) {
                                    try {
                                        i4 = i7;
                                    } catch (dhkf e8) {
                                        e = e8;
                                        i4 = i7;
                                    } catch (NoSuchMethodException e9) {
                                        e = e9;
                                        i4 = i7;
                                    }
                                    try {
                                        dhja.d(a, "Checking carrier privileges with subId=%d", Integer.valueOf(i8));
                                        if (dhkx.a(context).b(strTrim, i8)) {
                                            I(strD);
                                            z = true;
                                            break;
                                        }
                                    } catch (dhkf e10) {
                                        e = e10;
                                        dhja.j(e, a, "Can't check carrier privileges for package, missing permissions", new Object[0]);
                                        i7 = i4;
                                    } catch (NoSuchMethodException e11) {
                                        e = e11;
                                        dhja.j(e, a, "Platform does not have API to check carrier privileges", new Object[0]);
                                        i7 = i4;
                                    }
                                    i7 = i4;
                                }
                            }
                            i4 = i7;
                            z = false;
                            if (z) {
                            }
                            strL = this.n.l();
                            boolean z2222 = !dhim.a(strS, strL);
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar5222 = (ewkl) ewkkVar.instance;
                            ewklVar5222.b |= 2;
                            ewklVar5222.d = z2222;
                            if (craf.b) {
                            }
                            iD2 = i4;
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar62222 = (ewkl) ewkkVar.instance;
                            ewklVar62222.b |= 2048;
                            ewklVar62222.j = iD2;
                            dhip dhipVar22222 = a;
                            Boolean boolValueOf4222 = Boolean.valueOf(z2222);
                            dhiz dhizVar5222 = dhiz.SIM_ID;
                            String strC11222 = dhizVar5222.c(strS);
                            String strC22222 = dhizVar5222.c(strL);
                            Boolean boolValueOf22222 = Boolean.valueOf(z);
                            int i102222 = 0;
                            Integer numValueOf5222 = Integer.valueOf(i8);
                            Integer numValueOf22222 = Integer.valueOf(i9);
                            char c42222 = 6;
                            int i112222 = 1;
                            Object[] objArr8222 = new Object[6];
                            objArr8222[0] = boolValueOf4222;
                            objArr8222[1] = strC11222;
                            objArr8222[i5] = strC22222;
                            objArr8222[i3] = boolValueOf22222;
                            objArr8222[c] = numValueOf5222;
                            objArr8222[c2] = numValueOf22222;
                            dhja.l(dhipVar22222, "SIM changed: %b. current id: %s; stored id: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr8222);
                            dhes dhesVar5222 = this.n;
                            dhesVar5222.b.e(strS);
                            dhesVar5222.k.e(numValueOf5222);
                            dhesVar5222.l.e(numValueOf22222);
                            dhkvVarG2 = G(context, i8);
                            if (dhkvVarG2 == null) {
                            }
                            if (TextUtils.isEmpty(subscriberId)) {
                            }
                            dhesVar5222.d.e(subscriberId);
                            J(context, i8);
                            if (craf.b) {
                            }
                            char c52222 = c42222;
                            if (dhka.f(context)) {
                            }
                            String strK22222 = K(context, i8);
                            dhes dhesVar32222 = this.n;
                            dhesVar32222.g.e(strK22222);
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar72222 = (ewkl) ewkkVar.instance;
                            strK22222.getClass();
                            ewklVar72222.b |= 8;
                            ewklVar72222.f = strK22222;
                            dhkv dhkvVarG52222 = G(context, i8);
                            if (dhkvVarG52222 == null) {
                            }
                            if (TextUtils.isEmpty(simOperatorName)) {
                            }
                            dhesVar32222.h.e(simOperatorName);
                            dhkv dhkvVarG62222 = G(context, i8);
                            if (dhkvVarG62222 == null) {
                            }
                            if (TextUtils.isEmpty(strK)) {
                            }
                            dhesVar32222.i.e(strK);
                            dhesVar32222.j.e(Boolean.valueOf(z));
                            if (true != z) {
                            }
                            ewkkVar.copyOnWrite();
                            ewkl ewklVar82222 = (ewkl) ewkkVar.instance;
                            ewklVar82222.e = i12 - 1;
                            ewklVar82222.b |= 4;
                            dhkv dhkvVarG72222 = G(context, i8);
                            if (dhkvVarG72222 == null) {
                            }
                            if (TextUtils.isEmpty(strH)) {
                            }
                            dhesVar32222.m.e(strH);
                            dhip dhipVar52222 = a;
                            dhiz dhizVar32222 = dhiz.SIM_ID;
                            dhes dhesVar42222 = this.n;
                            String strC52222 = dhizVar32222.c(dhesVar42222.l());
                            String strC62222 = dhiz.IMSI.c(dhesVar42222.j());
                            dhiz dhizVar42222 = dhiz.PHONE_NUMBER;
                            String strC72222 = dhizVar42222.c(dhesVar42222.k());
                            String strC82222 = dhizVar42222.c(dhesVar42222.h());
                            String strC92222 = dhiz.SIM_OPERATOR.c(dhesVar42222.m());
                            String strC102222 = dhiz.SIM_GID.c(dhesVar42222.i());
                            Boolean boolValueOf32222 = Boolean.valueOf(dhesVar42222.t());
                            Integer numValueOf32222 = Integer.valueOf(dhesVar42222.b());
                            Integer numValueOf42222 = Integer.valueOf(dhesVar42222.a());
                            Object[] objArr72222 = new Object[9];
                            objArr72222[0] = strC52222;
                            objArr72222[1] = strC62222;
                            objArr72222[2] = strC72222;
                            objArr72222[3] = strC82222;
                            objArr72222[c] = strC92222;
                            objArr72222[c2] = strC102222;
                            objArr72222[c52222] = boolValueOf32222;
                            objArr72222[7] = numValueOf32222;
                            objArr72222[8] = numValueOf42222;
                            dhja.l(dhipVar52222, "Updated SIM info: currentSimId: %s; imsi: %s; rawMsisdn: %s; formattedMsisdn: %s; mccmnc: %s; gid1: %s; isFiDevice: %b; subId: %d; slotIndex: %d", objArr72222);
                            if (TextUtils.isEmpty(strL)) {
                            }
                            ewkk ewkkVar22222 = (ewkk) ((ewkl) ewkkVar.build()).toBuilder();
                            ewkkVar22222.copyOnWrite();
                            ewkl ewklVar102222 = (ewkl) ewkkVar22222.instance;
                            ewklVar102222.c = 1;
                            ewklVar102222.b |= 1;
                            ewkl ewklVar112222 = (ewkl) ewkkVar22222.build();
                            u(ewklVar112222);
                            this.m.e(ewklVar112222);
                            E(context, ewklVar112222);
                        }
                    } catch (IllegalStateException e12) {
                        dhja.j(e12, a, "SIM card is currently unavailable, could be absent", new Object[0]);
                    }
                } catch (dhkf e13) {
                    dhja.j(e13, a, "No permissions to access telephony", new Object[0]);
                }
            }
        } else {
            if (!"ABSENT".equals(str)) {
                dhja.l(dhipVar, "Ignoring SIM state: %s", str);
                return;
            }
            if (B(context) == 1 || i2 == this.n.a()) {
                dhja.l(dhipVar, "SIM state ABSENT", new Object[0]);
                ewkk ewkkVar3 = (ewkk) ewkl.a.createBuilder();
                ewkkVar3.copyOnWrite();
                ewkl ewklVar12 = (ewkl) ewkkVar3.instance;
                ewklVar12.c = 2;
                ewklVar12.b |= 1;
                ewkl ewklVar13 = (ewkl) ewkkVar3.build();
                u(ewklVar13);
                this.m.e(ewklVar13);
                E(this.h, ewklVar13);
            }
        }
        this.k = b(context);
        this.l = a(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized void x(Context context) {
        dhks dhksVarB = dhks.b(context);
        this.b = B(context);
        for (int i = 0; i < this.b; i++) {
            try {
                try {
                    SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = dhksVarB.a.getActiveSubscriptionInfoForSimSlotIndex(i);
                    dhja.d(a, "Slot#%d: SubscriptionInfo=%s", Integer.valueOf(i), dhiz.GENERIC.c(activeSubscriptionInfoForSimSlotIndex));
                    if (activeSubscriptionInfoForSimSlotIndex == null) {
                        this.j.put(i, new dhex(i, -1, 0, 0, null, "ABSENT"));
                    } else {
                        String str = "";
                        try {
                            TelephonyManager telephonyManagerE = dhkv.g(context).e(activeSubscriptionInfoForSimSlotIndex.getSubscriptionId());
                            str = (telephonyManagerE == null || telephonyManagerE.getSimState() != 5) ? "ABSENT" : "LOADED";
                        } catch (dhkf unused) {
                            dhja.h(a, "Permission is required for TelephonyManager", new Object[0]);
                        }
                        this.j.put(i, new dhex(i, activeSubscriptionInfoForSimSlotIndex.getSubscriptionId(), activeSubscriptionInfoForSimSlotIndex.getMcc(), activeSubscriptionInfoForSimSlotIndex.getMnc(), activeSubscriptionInfoForSimSlotIndex.getIccId(), str));
                    }
                } catch (SecurityException e) {
                    throw new dhkf("READ_PHONE_STATE permission is missing.", e);
                }
            } catch (dhkf unused2) {
                dhja.h(a, "Permission is required for SubscriptionManager", new Object[0]);
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void y(Context context, int i, int i2, String str) {
        if (i < 0) {
            dhja.h(a, "Invalid slotId %d", Integer.valueOf(i));
            return;
        }
        if (this.b > 1 && "LOADED".equals(str)) {
            x(context);
            if (i2 < 0) {
                SparseArray sparseArray = this.j;
                if (sparseArray.get(i) != null) {
                    i2 = ((dhex) sparseArray.get(i)).b;
                }
            }
        }
        int i3 = i2;
        dhex dhexVarF = F(i3);
        if (dhexVarF != null) {
            this.j.delete(dhexVarF.a);
            if ("NOT_READY".equals(str) && "LOADED".equals(dhexVarF.f)) {
                dhja.l(a, "Unexpected SIM_NOT_READY.", new Object[0]);
                str = "ABSENT";
            }
        }
        this.j.put(i, new dhex(i, i3, 0, 0, null, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean z() {
        for (int i = 0; i < this.b; i++) {
            SparseArray sparseArray = this.j;
            if (sparseArray.get(i) == null) {
                return false;
            }
            String str = ((dhex) sparseArray.get(i)).f;
            if (!"ABSENT".equals(str) && !"LOADED".equals(str) && !"LOCKED".equals(str)) {
                return false;
            }
        }
        return true;
    }
}
