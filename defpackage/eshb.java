package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.IOException;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eshb implements eshc {
    public static final Object a = new Object();
    private static final ThreadFactory g = new esha();
    public final erzj b;
    public final eshw c;
    public final eshp d;
    public final eshk e;
    public final esho f;
    private final Object h;
    private final ExecutorService i;
    private final ExecutorService j;
    private String k;
    private final Set l;
    private final List m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eshb(erzj erzjVar, esgu esguVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ThreadFactory threadFactory = g;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, timeUnit, linkedBlockingQueue, threadFactory);
        eshw eshwVar = new eshw(erzjVar.a(), esguVar);
        eshp eshpVar = new eshp(erzjVar);
        eshk eshkVarB = eshk.b();
        esho eshoVar = new esho(erzjVar);
        int i = eshi.a;
        this.h = new Object();
        this.l = new HashSet();
        this.m = new ArrayList();
        this.b = erzjVar;
        this.c = eshwVar;
        this.d = eshpVar;
        this.e = eshkVarB;
        this.f = eshoVar;
        this.i = threadPoolExecutor;
        this.j = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized String k() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(eshj eshjVar) {
        synchronized (this.h) {
            this.m.add(eshjVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m() {
        dclh.l(c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dclh.l(d(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dclh.l(b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        String strC = c();
        long j = eshk.a;
        dclh.b(strC.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        dclh.b(eshk.b.matcher(b()).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eshc
    public final defn a() {
        m();
        String strK = k();
        if (strK != null) {
            return degc.c(strK);
        }
        defr defrVar = new defr();
        l(new eshg(defrVar));
        defv defvVar = defrVar.a;
        this.i.execute(new Runnable() { // from class: esgy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        });
        return defvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String b() {
        return this.b.e().a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String c() {
        return this.b.e().b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String d() {
        return this.b.e().d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Exception exc) {
        synchronized (this.h) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                if (((eshj) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(eshr eshrVar) {
        synchronized (this.h) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                if (((eshj) it.next()).b(eshrVar)) {
                    it.remove();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void g(String str) {
        this.k = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void h(eshr eshrVar, eshr eshrVar2) {
        Set set = this.l;
        if (set.size() != 0 && !((eshn) eshrVar).a.equals(((eshn) eshrVar2).a)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((eshl) it.next()).a();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067 A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:5:0x000d, B:7:0x0019, B:9:0x0025, B:48:0x0075, B:49:0x0079, B:11:0x002b, B:13:0x0033, B:14:0x0037, B:35:0x0061, B:37:0x0067, B:47:0x0074, B:15:0x0038, B:19:0x0043, B:21:0x0045, B:22:0x0047, B:33:0x005f, B:41:0x006e, B:44:0x0071), top: B:62:0x000d, outer: #2, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        eshr eshrVarA;
        String strA;
        String string;
        synchronized (a) {
            erzj erzjVar = this.b;
            esgw esgwVarB = esgw.b(erzjVar.a());
            try {
                eshrVarA = this.d.a();
                if (eshrVarA.k()) {
                    if ((erzjVar.g().equals("CHIME_ANDROID_SDK") || erzjVar.k()) && ((eshn) eshrVarA).g == 1) {
                        esho eshoVar = this.f;
                        SharedPreferences sharedPreferences = eshoVar.b;
                        synchronized (sharedPreferences) {
                            synchronized (sharedPreferences) {
                                strA = null;
                                string = sharedPreferences.getString("|S|id", null);
                            }
                            if (TextUtils.isEmpty(string)) {
                                string = eshi.a();
                            }
                        }
                        if (string == null) {
                            SharedPreferences sharedPreferences2 = eshoVar.b;
                            synchronized (sharedPreferences2) {
                                String string2 = sharedPreferences2.getString("|S||P|", null);
                                if (string2 != null) {
                                    PublicKey publicKeyB = esho.b(string2);
                                    if (publicKeyB != null) {
                                        strA = esho.a(publicKeyB);
                                    }
                                }
                            }
                            string = strA;
                        }
                        if (TextUtils.isEmpty(string)) {
                        }
                    } else {
                        string = eshi.a();
                    }
                    eshp eshpVar = this.d;
                    eshm eshmVar = new eshm(eshrVarA);
                    eshmVar.a = string;
                    eshmVar.c(3);
                    eshrVarA = eshmVar.a();
                    eshpVar.b(eshrVarA);
                }
            } finally {
                if (esgwVarB != null) {
                    esgwVarB.a();
                }
            }
        }
        f(eshrVarA);
        this.j.execute(new Runnable() { // from class: esgx
            /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x01aa A[Catch: eshd -> 0x01ab, TRY_ENTER, TRY_LEAVE, TryCatch #2 {eshd -> 0x01ab, blocks: (B:9:0x001b, B:11:0x0023, B:13:0x0029, B:15:0x0031, B:21:0x0059, B:22:0x006a, B:23:0x0071, B:24:0x0072, B:25:0x0078, B:26:0x0098, B:28:0x009a, B:30:0x00a2, B:32:0x00aa, B:33:0x00ae, B:54:0x00ed, B:58:0x0111, B:59:0x0116, B:60:0x011d, B:61:0x011e, B:89:0x01aa, B:52:0x00eb, B:34:0x00af, B:36:0x00b4, B:38:0x00c6, B:40:0x00cc, B:42:0x00d4, B:45:0x00e1, B:47:0x00e4, B:48:0x00e7), top: B:104:0x001b, inners: #5 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() throws eshd {
                esgw esgwVarB2;
                eshr eshrVarA2;
                String str;
                int i;
                eshr eshrVarA3;
                Object obj = eshb.a;
                eshb eshbVar = this.a;
                synchronized (obj) {
                    esgwVarB2 = esgw.b(eshbVar.b.a());
                    try {
                        eshrVarA2 = eshbVar.d.a();
                    } finally {
                        if (esgwVarB2 != null) {
                            esgwVarB2.a();
                        }
                    }
                }
                try {
                    if (eshrVarA2.j() || eshrVarA2.m()) {
                        String str2 = ((eshn) eshrVarA2).a;
                        if (str2 == null || str2.length() != 11) {
                            str = null;
                            eshy eshyVarB = eshbVar.c.b(eshbVar.b(), ((eshn) eshrVarA2).a, eshbVar.d(), eshbVar.c(), str);
                            i = ((esht) eshyVarB).d;
                            int i2 = i - 1;
                            if (i != 0) {
                                throw null;
                            }
                            if (i2 == 0) {
                                String str3 = ((esht) eshyVarB).a;
                                String str4 = ((esht) eshyVarB).b;
                                long jA = eshbVar.e.a();
                                esib esibVar = ((esht) eshyVarB).c;
                                String str5 = ((eshv) esibVar).a;
                                long j = ((eshv) esibVar).b;
                                eshm eshmVar2 = new eshm(eshrVarA2);
                                eshmVar2.a = str3;
                                eshmVar2.c(4);
                                eshmVar2.b = str5;
                                eshmVar2.c = str4;
                                eshmVar2.b(j);
                                eshmVar2.d(jA);
                                eshrVarA3 = eshmVar2.a();
                            } else {
                                if (i2 != 1) {
                                    throw new eshd("Firebase Installations Service is unavailable. Please try again later.");
                                }
                                eshrVarA3 = eshrVarA2.n();
                            }
                        } else {
                            esho eshoVar2 = eshbVar.f;
                            SharedPreferences sharedPreferences3 = eshoVar2.b;
                            synchronized (sharedPreferences3) {
                                String[] strArr = esho.a;
                                for (int i3 = 0; i3 < 4; i3++) {
                                    String string3 = sharedPreferences3.getString(a.n(strArr[i3], eshoVar2.c, "|T|", "|"), null);
                                    if (string3 != null && !string3.isEmpty()) {
                                        if (string3.startsWith("{")) {
                                            try {
                                                string3 = new JSONObject(string3).getString("token");
                                            } catch (JSONException unused) {
                                                string3 = null;
                                            }
                                        }
                                        str = string3;
                                    }
                                }
                                str = null;
                            }
                            eshy eshyVarB2 = eshbVar.c.b(eshbVar.b(), ((eshn) eshrVarA2).a, eshbVar.d(), eshbVar.c(), str);
                            i = ((esht) eshyVarB2).d;
                            int i22 = i - 1;
                            if (i != 0) {
                            }
                        }
                    } else {
                        eshk eshkVar = eshbVar.e;
                        if (!eshkVar.c(eshrVarA2)) {
                            return;
                        }
                        esib esibVarC = eshbVar.c.c(eshbVar.b(), ((eshn) eshrVarA2).a, eshbVar.d(), ((eshn) eshrVarA2).c);
                        int i4 = ((eshv) esibVarC).c;
                        int i5 = i4 - 1;
                        if (i4 == 0) {
                            throw null;
                        }
                        if (i5 == 0) {
                            String str6 = ((eshv) esibVarC).a;
                            long j2 = ((eshv) esibVarC).b;
                            long jA2 = eshkVar.a();
                            eshm eshmVar3 = new eshm(eshrVarA2);
                            eshmVar3.b = str6;
                            eshmVar3.b(j2);
                            eshmVar3.d(jA2);
                            eshrVarA3 = eshmVar3.a();
                        } else if (i5 == 1) {
                            eshrVarA3 = eshrVarA2.n();
                        } else {
                            if (i5 != 2) {
                                throw new eshd("Firebase Installations Service is unavailable. Please try again later.");
                            }
                            eshbVar.g(null);
                            eshm eshmVar4 = new eshm(eshrVarA2);
                            eshmVar4.c(2);
                            eshrVarA3 = eshmVar4.a();
                        }
                    }
                    synchronized (eshb.a) {
                        esgwVarB2 = esgw.b(eshbVar.b.a());
                        try {
                            eshbVar.d.b(eshrVarA3);
                            if (esgwVarB2 != null) {
                                esgwVarB2.a();
                            }
                        } finally {
                            if (esgwVarB2 != null) {
                                esgwVarB2.a();
                            }
                        }
                    }
                    eshbVar.h(eshrVarA2, eshrVarA3);
                    if (eshrVarA3.l()) {
                        eshbVar.g(((eshn) eshrVarA3).a);
                    }
                    if (eshrVarA3.j()) {
                        eshbVar.e(new eshd());
                    } else if (eshrVarA3.k()) {
                        eshbVar.e(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                    } else {
                        eshbVar.f(eshrVarA3);
                    }
                } catch (eshd e) {
                    eshbVar.e(e);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eshc
    public final defn j() {
        m();
        defr defrVar = new defr();
        l(new eshf(this.e, defrVar));
        defv defvVar = defrVar.a;
        this.i.execute(new Runnable() { // from class: esgz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        });
        return defvVar;
    }
}
