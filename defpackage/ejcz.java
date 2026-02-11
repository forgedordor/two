package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejcz implements ejcj {
    public final Context a;
    public final fcsu b;
    public final fcsu c;
    public final ekrg d;
    public final AtomicReference e;
    private final fcsu f;
    private final fdjx g;
    private final fcsu h;
    private final Set i;
    private final fctc j;
    private final fctc k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejcz(Context context, fcsu fcsuVar, fdjx fdjxVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.a = context;
        this.f = fcsuVar;
        this.g = fdjxVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.h = fcsuVar4;
        this.d = ekrg.c("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl");
        this.i = new LinkedHashSet();
        this.j = fctd.a(new fdae() { // from class: ejck
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Context context2;
                ExecutorService executorService;
                Executor executor;
                Duration duration;
                ScheduledExecutorService scheduledExecutorService;
                ejcz ejczVar = this.a;
                ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new smm("AiCoreClientWorker"));
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new smm("AiCoreClientScheduler"));
                smr smrVar = new smr();
                smrVar.a = ejczVar.a;
                smrVar.b(sml.a);
                if (executorServiceNewCachedThreadPool == null) {
                    throw new NullPointerException("Null workerExecutor");
                }
                smrVar.b = executorServiceNewCachedThreadPool;
                smrVar.a();
                Duration duration2 = Duration.ZERO;
                if (duration2 == null) {
                    throw new NullPointerException("Null autoUnbindTimeoutMs");
                }
                smrVar.e = duration2;
                if (scheduledExecutorServiceNewScheduledThreadPool == null) {
                    throw new NullPointerException("Null autoUnbindScheduledExecutor");
                }
                smrVar.f = scheduledExecutorServiceNewScheduledThreadPool;
                smrVar.g = true;
                smrVar.h = (byte) (smrVar.h | 2);
                smrVar.b((Executor) ejczVar.b.b());
                smrVar.a();
                if (smrVar.h == 3 && (context2 = smrVar.a) != null && (executorService = smrVar.b) != null && (executor = smrVar.c) != null && (duration = smrVar.e) != null && (scheduledExecutorService = smrVar.f) != null) {
                    return ejcc.a(new sms(context2, executorService, executor, smrVar.d, duration, scheduledExecutorService, smrVar.g));
                }
                StringBuilder sb = new StringBuilder();
                if (smrVar.a == null) {
                    sb.append(" context");
                }
                if (smrVar.b == null) {
                    sb.append(" workerExecutor");
                }
                if (smrVar.c == null) {
                    sb.append(" callbackExecutor");
                }
                if ((smrVar.h & 1) == 0) {
                    sb.append(" bindImportantEnabled");
                }
                if (smrVar.e == null) {
                    sb.append(" autoUnbindTimeoutMs");
                }
                if (smrVar.f == null) {
                    sb.append(" autoUnbindScheduledExecutor");
                }
                if ((smrVar.h & 2) == 0) {
                    sb.append(" autoDownloadEnabled");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
        });
        Object objB = fcsuVar4.b();
        objB.getClass();
        this.e = new AtomicReference(new ejcp((eony) objB));
        this.k = fctd.a(new fdae() { // from class: ejcl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws Resources.NotFoundException {
                String[] stringArray = this.a.a.getResources().getStringArray(R.array.suggested_text_starters);
                stringArray.getClass();
                return fcur.M(stringArray);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object m(int i, Integer num, fcxy fcxyVar) {
        return num != null ? fdxs.c(h().b(i, num.intValue()), fcxyVar) : fdxs.c(h().a(i), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void n(smq smqVar, boolean z) {
        ejcp ejcpVar = (ejcp) this.e.get();
        if (ejcpVar.c()) {
            ejcpVar.b();
        } else if (z) {
            return;
        }
        fdil.d(this.g, null, null, new ejcx(this, smqVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final spk o(ezdx ezdxVar) {
        evtg<ezdv> evtgVar = ezdxVar.b;
        evtgVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
        for (ezdv ezdvVar : evtgVar) {
            arrayList.add(new spe(ezdvVar.b == 30 ? (String) ezdvVar.c : "", "User".concat(String.valueOf(ezdvVar.d))));
        }
        ekgb ekgbVarN = ekgb.n(arrayList);
        smy smyVar = smy.a;
        if (ekgbVarN != null) {
            return new spf(ekgbVarN, smyVar);
        }
        throw new IllegalStateException("Missing required properties:".concat(" messages"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejcj
    public final Object a(List list, fcxy fcxyVar) {
        return k(list, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        if (r11 != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ejcj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezdx ezdxVar, int i, long j, fcxy fcxyVar) throws Throwable {
        ejcv ejcvVar;
        if (fcxyVar instanceof ejcv) {
            ejcvVar = (ejcv) fcxyVar;
            int i2 = ejcvVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ejcvVar.d = i2 - Integer.MIN_VALUE;
            } else {
                ejcvVar = new ejcv(this, fcxyVar);
            }
        }
        Object objI = ejcvVar.b;
        Object obj = fcyl.a;
        int i3 = ejcvVar.d;
        try {
            if (i3 == 0) {
                fctl.b(objI);
                ejcvVar.e = ezdxVar;
                ejcvVar.a = j;
                ejcvVar.d = 1;
                objI = i(i, null, ejcvVar);
                if (objI != obj) {
                }
                return obj;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objI);
                return new Integer(((smx) objI).a());
            }
            j = ejcvVar.a;
            ezdxVar = ejcvVar.e;
            fctl.b(objI);
            smq smqVar = (smq) objI;
            if (smqVar == null) {
                return null;
            }
            spk spkVarO = o(ezdxVar);
            ListenableFuture listenableFutureP = eork.p(ejcc.c(h(), smqVar, new ejcr(this)).b(spkVarO), j, TimeUnit.SECONDS, (ScheduledExecutorService) this.f.b());
            listenableFutureP.getClass();
            ejcvVar.e = null;
            ejcvVar.d = 2;
            objI = fdxs.c(listenableFutureP, ejcvVar);
        } catch (Throwable th) {
            ekrw ekrwVarJ = this.d.j();
            ekrwVarJ.X(eksq.a, "BuglePenpal");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl", "getTokenCount", 395, "PenpalOnDeviceClientImpl.kt")).q("Getting token count failed");
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0258 A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0262 A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026b A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0145 A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019f A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01db A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, LOOP:3: B:74:0x01d5->B:76:0x01db, LOOP_END, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0205 A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0243 A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024e A[Catch: Exception -> 0x0033, TimeoutException -> 0x0036, smo -> 0x0039, TryCatch #2 {TimeoutException -> 0x0036, smo -> 0x0039, Exception -> 0x0033, blocks: (B:13:0x002e, B:54:0x0130, B:55:0x013f, B:57:0x0145, B:59:0x0156, B:60:0x015a, B:61:0x0168, B:63:0x016e, B:65:0x018c, B:66:0x0190, B:67:0x0199, B:69:0x019f, B:71:0x01b4, B:72:0x01bc, B:73:0x01c2, B:74:0x01d5, B:76:0x01db, B:77:0x01ee, B:78:0x01ff, B:80:0x0205, B:81:0x0215, B:82:0x0218, B:91:0x0232, B:83:0x021b, B:84:0x021e, B:85:0x0221, B:86:0x0224, B:87:0x0227, B:88:0x022a, B:89:0x022d, B:90:0x0230, B:30:0x00b8, B:32:0x00bf, B:33:0x00d6, B:34:0x00d9, B:110:0x0280, B:111:0x0283, B:35:0x00dd, B:36:0x00e4, B:44:0x00f3, B:46:0x00fa, B:48:0x00fe, B:51:0x0104, B:93:0x023a, B:95:0x0243, B:96:0x0248, B:98:0x024e, B:99:0x0253, B:101:0x0258, B:102:0x025d, B:104:0x0262, B:105:0x0267, B:107:0x026b, B:108:0x0270, B:109:0x027f, B:112:0x0284, B:113:0x028b), top: B:123:0x0026 }] */
    @Override // defpackage.ejcj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, epiv epivVar, int i, int i2, Integer num, long j, fcxy fcxyVar) throws Throwable {
        ejcw ejcwVar;
        int i3;
        String str2;
        long j2;
        epiv epivVar2;
        String str3;
        smy smyVar;
        int i4;
        Iterator it;
        epiv epivVar3;
        int i5 = i;
        if (fcxyVar instanceof ejcw) {
            ejcwVar = (ejcw) fcxyVar;
            int i6 = ejcwVar.f;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ejcwVar.f = i6 - Integer.MIN_VALUE;
            } else {
                ejcwVar = new ejcw(this, fcxyVar);
            }
        }
        Object objC = ejcwVar.d;
        Object obj = fcyl.a;
        int i7 = ejcwVar.f;
        try {
            if (i7 == 0) {
                fctl.b(objC);
                ejcwVar.g = str;
                ejcwVar.h = epivVar;
                ejcwVar.a = i5;
                i3 = i2;
                ejcwVar.b = i3;
                ejcwVar.c = j;
                ejcwVar.f = 1;
                Object objI = i(i5, num, ejcwVar);
                if (objI != obj) {
                    str2 = str;
                    objC = objI;
                    j2 = j;
                    epivVar2 = epivVar;
                }
                return obj;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = ejcwVar.a;
                fctl.b(objC);
                ekgb ekgbVarB = ((soz) objC).b();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : ekgbVarB) {
                    if (!fdgn.H(((spd) obj2).c())) {
                        arrayList.add(obj2);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    spd spdVar = (spd) obj3;
                    if (hashSet.add(new fcti(Integer.valueOf(spdVar.b()), spdVar.c()))) {
                        arrayList2.add(obj3);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj4 : arrayList2) {
                    Integer numValueOf = Integer.valueOf(((spd) obj4).b());
                    Object arrayList3 = linkedHashMap.get(numValueOf);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList3);
                    }
                    ((List) arrayList3).add(obj4);
                }
                Collection collectionValues = linkedHashMap.values();
                ArrayList arrayList4 = new ArrayList(fcva.p(collectionValues, 10));
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    arrayList4.add(ejco.a((List) it.next(), new fdap() { // from class: ejcn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj5) {
                            spd spdVar2 = (spd) obj5;
                            spdVar2.getClass();
                            return spdVar2.c();
                        }
                    }, i4));
                }
                List<spd> listQ = fcva.q(arrayList4);
                ArrayList arrayList5 = new ArrayList(fcva.p(listQ, 10));
                for (spd spdVar2 : listQ) {
                    String strC = spdVar2.c();
                    switch (spdVar2.b()) {
                        case 0:
                            epivVar3 = epiv.TONE_UNSPECIFIED;
                            break;
                        case 1:
                            epivVar3 = epiv.TONE_FORMAL;
                            break;
                        case 2:
                            epivVar3 = epiv.TONE_CONCISE;
                            break;
                        case 3:
                            epivVar3 = epiv.TONE_SHAKESPEARE;
                            break;
                        case 4:
                            epivVar3 = epiv.TONE_CHILL;
                            break;
                        case 5:
                            epivVar3 = epiv.TONE_REPHRASE;
                            break;
                        case 6:
                            epivVar3 = epiv.TONE_RHYMES;
                            break;
                        case 7:
                            epivVar3 = epiv.TONE_EXCITED;
                            break;
                        default:
                            epivVar3 = epiv.UNRECOGNIZED;
                            break;
                    }
                    arrayList5.add(new ejce(strC, epivVar3));
                }
                return arrayList5;
            }
            long j3 = ejcwVar.c;
            int i8 = ejcwVar.b;
            int i9 = ejcwVar.a;
            epivVar2 = ejcwVar.h;
            str2 = ejcwVar.g;
            fctl.b(objC);
            j2 = j3;
            i3 = i8;
            i5 = i9;
            smq smqVar = (smq) objC;
            if (smqVar == null) {
                throw new ejde(a.e(i5, "Feature ", " not available"), null, 7, null, null, 26);
            }
            ekrw ekrwVarH = this.d.h();
            ekrwVarH.X(eksq.a, "BuglePenpal");
            ((ekrd) ekrwVarH.h("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl", "magicRewriteMessageV2", 139, "PenpalOnDeviceClientImpl.kt")).u("Found feature with id: %d, version: %s", i5, smqVar.d());
            smp smpVarB = ejcc.b(h(), smqVar, new ejcr(this));
            sos sosVar = new sos();
            if (str2 == null) {
                throw new NullPointerException("Null message");
            }
            sosVar.a = str2;
            int i10 = 0;
            sosVar.a(0);
            sosVar.d = (byte) (sosVar.d | 6);
            sosVar.c = smy.a;
            switch (epivVar2) {
                case TONE_UNSPECIFIED:
                    sosVar.a(i10);
                    if (sosVar.d == 7 && (str3 = sosVar.a) != null && (smyVar = sosVar.c) != null) {
                        ListenableFuture listenableFutureP = eork.p(smpVarB.a(new sot(str3, sosVar.b, smyVar)), j2, TimeUnit.SECONDS, (ScheduledExecutorService) this.f.b());
                        listenableFutureP.getClass();
                        ejcwVar.g = null;
                        ejcwVar.h = null;
                        ejcwVar.a = i3;
                        ejcwVar.f = 2;
                        objC = fdxs.c(listenableFutureP, ejcwVar);
                        if (objC != obj) {
                            i4 = i3;
                            ekgb ekgbVarB2 = ((soz) objC).b();
                            ArrayList arrayList6 = new ArrayList();
                            while (r2.hasNext()) {
                            }
                            HashSet hashSet2 = new HashSet();
                            ArrayList arrayList22 = new ArrayList();
                            while (r3.hasNext()) {
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            while (r3.hasNext()) {
                            }
                            Collection collectionValues2 = linkedHashMap2.values();
                            ArrayList arrayList42 = new ArrayList(fcva.p(collectionValues2, 10));
                            it = collectionValues2.iterator();
                            while (it.hasNext()) {
                            }
                            List<spd> listQ2 = fcva.q(arrayList42);
                            ArrayList arrayList52 = new ArrayList(fcva.p(listQ2, 10));
                            while (r0.hasNext()) {
                            }
                            return arrayList52;
                        }
                        return obj;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (sosVar.a == null) {
                        sb.append(" message");
                    }
                    if ((sosVar.d & 1) == 0) {
                        sb.append(" tone");
                    }
                    if ((sosVar.d & 2) == 0) {
                        sb.append(" overrideRequestKind");
                    }
                    if ((sosVar.d & 4) == 0) {
                        sb.append(" maxDecodeSteps");
                    }
                    if (sosVar.c == null) {
                        sb.append(" userProperties");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                case TONE_FORMAL:
                    i10 = 1;
                    sosVar.a(i10);
                    if (sosVar.d == 7) {
                        ListenableFuture listenableFutureP2 = eork.p(smpVarB.a(new sot(str3, sosVar.b, smyVar)), j2, TimeUnit.SECONDS, (ScheduledExecutorService) this.f.b());
                        listenableFutureP2.getClass();
                        ejcwVar.g = null;
                        ejcwVar.h = null;
                        ejcwVar.a = i3;
                        ejcwVar.f = 2;
                        objC = fdxs.c(listenableFutureP2, ejcwVar);
                        if (objC != obj) {
                        }
                        return obj;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (sosVar.a == null) {
                    }
                    if ((sosVar.d & 1) == 0) {
                    }
                    if ((sosVar.d & 2) == 0) {
                    }
                    if ((sosVar.d & 4) == 0) {
                    }
                    if (sosVar.c == null) {
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                case TONE_CONCISE:
                    i10 = 2;
                    sosVar.a(i10);
                    if (sosVar.d == 7) {
                    }
                    StringBuilder sb22 = new StringBuilder();
                    if (sosVar.a == null) {
                    }
                    if ((sosVar.d & 1) == 0) {
                    }
                    if ((sosVar.d & 2) == 0) {
                    }
                    if ((sosVar.d & 4) == 0) {
                    }
                    if (sosVar.c == null) {
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb22.toString()));
                case TONE_SHAKESPEARE:
                    i10 = 3;
                    sosVar.a(i10);
                    if (sosVar.d == 7) {
                    }
                    StringBuilder sb222 = new StringBuilder();
                    if (sosVar.a == null) {
                    }
                    if ((sosVar.d & 1) == 0) {
                    }
                    if ((sosVar.d & 2) == 0) {
                    }
                    if ((sosVar.d & 4) == 0) {
                    }
                    if (sosVar.c == null) {
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb222.toString()));
                case TONE_CHILL:
                    i10 = 4;
                    sosVar.a(i10);
                    if (sosVar.d == 7) {
                    }
                    StringBuilder sb2222 = new StringBuilder();
                    if (sosVar.a == null) {
                    }
                    if ((sosVar.d & 1) == 0) {
                    }
                    if ((sosVar.d & 2) == 0) {
                    }
                    if ((sosVar.d & 4) == 0) {
                    }
                    if (sosVar.c == null) {
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb2222.toString()));
                case TONE_REPHRASE:
                    i10 = 5;
                    sosVar.a(i10);
                    if (sosVar.d == 7) {
                    }
                    StringBuilder sb22222 = new StringBuilder();
                    if (sosVar.a == null) {
                    }
                    if ((sosVar.d & 1) == 0) {
                    }
                    if ((sosVar.d & 2) == 0) {
                    }
                    if ((sosVar.d & 4) == 0) {
                    }
                    if (sosVar.c == null) {
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb22222.toString()));
                case TONE_RHYMES:
                    i10 = 6;
                    sosVar.a(i10);
                    if (sosVar.d == 7) {
                    }
                    StringBuilder sb222222 = new StringBuilder();
                    if (sosVar.a == null) {
                    }
                    if ((sosVar.d & 1) == 0) {
                    }
                    if ((sosVar.d & 2) == 0) {
                    }
                    if ((sosVar.d & 4) == 0) {
                    }
                    if (sosVar.c == null) {
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb222222.toString()));
                case TONE_EXCITED:
                    i10 = 7;
                    sosVar.a(i10);
                    if (sosVar.d == 7) {
                    }
                    StringBuilder sb2222222 = new StringBuilder();
                    if (sosVar.a == null) {
                    }
                    if ((sosVar.d & 1) == 0) {
                    }
                    if ((sosVar.d & 2) == 0) {
                    }
                    if ((sosVar.d & 4) == 0) {
                    }
                    if (sosVar.c == null) {
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb2222222.toString()));
                case UNRECOGNIZED:
                    throw new IllegalArgumentException("Unrecognized style");
                default:
                    throw new fctg();
            }
        } catch (TimeoutException e) {
            throw new ejde(null, e, 10, null, null, 25);
        } catch (smo e2) {
            throw ejdd.a(e2);
        } catch (Exception e3) {
            throw new ejde(null, e3, 1, null, null, 25);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f9 A[Catch: Exception -> 0x002d, TimeoutException -> 0x0032, smo -> 0x0037, TryCatch #2 {TimeoutException -> 0x0032, smo -> 0x0037, Exception -> 0x002d, blocks: (B:13:0x0028, B:38:0x00e4, B:39:0x00f3, B:41:0x00f9, B:43:0x010a, B:44:0x010e, B:45:0x011c, B:47:0x0122, B:49:0x0133, B:50:0x0137, B:51:0x014f, B:53:0x0155, B:35:0x00c1), top: B:65:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0122 A[Catch: Exception -> 0x002d, TimeoutException -> 0x0032, smo -> 0x0037, TryCatch #2 {TimeoutException -> 0x0032, smo -> 0x0037, Exception -> 0x002d, blocks: (B:13:0x0028, B:38:0x00e4, B:39:0x00f3, B:41:0x00f9, B:43:0x010a, B:44:0x010e, B:45:0x011c, B:47:0x0122, B:49:0x0133, B:50:0x0137, B:51:0x014f, B:53:0x0155, B:35:0x00c1), top: B:65:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155 A[Catch: Exception -> 0x002d, TimeoutException -> 0x0032, smo -> 0x0037, LOOP:2: B:51:0x014f->B:53:0x0155, LOOP_END, TRY_LEAVE, TryCatch #2 {TimeoutException -> 0x0032, smo -> 0x0037, Exception -> 0x002d, blocks: (B:13:0x0028, B:38:0x00e4, B:39:0x00f3, B:41:0x00f9, B:43:0x010a, B:44:0x010e, B:45:0x011c, B:47:0x0122, B:49:0x0133, B:50:0x0137, B:51:0x014f, B:53:0x0155, B:35:0x00c1), top: B:65:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ejcj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ezdx ezdxVar, int i, int i2, Integer num, long j, fcxy fcxyVar) throws Throwable {
        ejcy ejcyVar;
        int i3;
        Iterator it;
        if (fcxyVar instanceof ejcy) {
            ejcyVar = (ejcy) fcxyVar;
            int i4 = ejcyVar.f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ejcyVar.f = i4 - Integer.MIN_VALUE;
            } else {
                ejcyVar = new ejcy(this, fcxyVar);
            }
        }
        Object objI = ejcyVar.d;
        Object obj = fcyl.a;
        int i5 = ejcyVar.f;
        try {
            if (i5 == 0) {
                fctl.b(objI);
                ejcyVar.g = ezdxVar;
                ejcyVar.a = i;
                ejcyVar.b = i2;
                ejcyVar.c = j;
                ejcyVar.f = 1;
                objI = i(i, num, ejcyVar);
                if (objI != obj) {
                }
                return obj;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = ejcyVar.a;
                fctl.b(objI);
                ekgb ekgbVarB = ((spl) objI).b();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : ekgbVarB) {
                    if (!fdgn.H(((spp) obj2).c())) {
                        arrayList.add(obj2);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (hashSet.add(((spp) obj3).c())) {
                        arrayList2.add(obj3);
                    }
                }
                List listA = ejco.a(arrayList2, new fdap() { // from class: ejcm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        spp sppVar = (spp) obj4;
                        sppVar.getClass();
                        return sppVar.c();
                    }
                }, i3);
                ArrayList arrayList3 = new ArrayList(fcva.p(listA, 10));
                it = listA.iterator();
                while (it.hasNext()) {
                    arrayList3.add(fdgn.x(fdgn.A(((spp) it.next()).c(), "User0:")).toString());
                }
                return arrayList3;
            }
            j = ejcyVar.c;
            i2 = ejcyVar.b;
            i = ejcyVar.a;
            ezdxVar = ejcyVar.g;
            fctl.b(objI);
            smq smqVar = (smq) objI;
            if (smqVar != null && ezdxVar.b.size() <= 0) {
                return fcva.am(fcva.c((List) this.k.a()), 8);
            }
            if (smqVar == null) {
                throw new ejde(a.e(i, "Feature ", " not available"), null, 7, null, null, 26);
            }
            ekrw ekrwVarH = this.d.h();
            ekrwVarH.X(eksq.a, "BuglePenpal");
            ((ekrd) ekrwVarH.h("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl", "smarterRepliesV2", 242, "PenpalOnDeviceClientImpl.kt")).u("Found feature with id: %d, version: %s", i, smqVar.d());
            spk spkVarO = o(ezdxVar);
            ListenableFuture listenableFutureP = eork.p(ejcc.c(h(), smqVar, new ejcr(this)).a(spkVarO), j, TimeUnit.SECONDS, (ScheduledExecutorService) this.f.b());
            listenableFutureP.getClass();
            ejcyVar.g = null;
            ejcyVar.a = i2;
            ejcyVar.f = 2;
            objI = fdxs.c(listenableFutureP, ejcyVar);
            if (objI != obj) {
                i3 = i2;
                ekgb ekgbVarB2 = ((spl) objI).b();
                ArrayList arrayList4 = new ArrayList();
                while (r9.hasNext()) {
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList22 = new ArrayList();
                while (r10.hasNext()) {
                }
                List listA2 = ejco.a(arrayList22, new fdap() { // from class: ejcm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        spp sppVar = (spp) obj4;
                        sppVar.getClass();
                        return sppVar.c();
                    }
                }, i3);
                ArrayList arrayList32 = new ArrayList(fcva.p(listA2, 10));
                it = listA2.iterator();
                while (it.hasNext()) {
                }
                return arrayList32;
            }
            return obj;
        } catch (TimeoutException e) {
            throw new ejde(null, e, 10, null, null, 25);
        } catch (smo e2) {
            throw ejdd.a(e2);
        } catch (Exception e3) {
            throw new ejde(null, e3, 1, null, null, 25);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejcj
    public final String e(ezdx ezdxVar) {
        ezdxVar.getClass();
        ekgb<sko> ekgbVar = o(ezdxVar).d().a;
        ekgbVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
        for (sko skoVar : ekgbVar) {
            arrayList.add(skoVar.a + ": " + skoVar.b);
        }
        return fcva.aF(arrayList, "\n", null, null, null, 62);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejcj
    public final String f(ezdx ezdxVar) {
        ezdxVar.getClass();
        String str = String.format("Given the conversation history between User0 and User1, predict what User0 will likely say next.\nConversation:\n%s\n\nUser0's Response: <ctrl23>", Arrays.copyOf(new Object[]{e(ezdxVar)}, 1));
        str.getClass();
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejcj
    public final void g() {
        fdil.d(this.g, null, null, new ejcq(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final smj h() {
        return (smj) this.j.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, Integer num, fcxy fcxyVar) throws Throwable {
        ejcs ejcsVar;
        if (fcxyVar instanceof ejcs) {
            ejcsVar = (ejcs) fcxyVar;
            int i2 = ejcsVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ejcsVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ejcsVar = new ejcs(this, fcxyVar);
            }
        }
        Object objJ = ejcsVar.a;
        Object obj = fcyl.a;
        int i3 = ejcsVar.c;
        if (i3 == 0) {
            fctl.b(objJ);
            ejcsVar.c = 1;
            objJ = j(i, num, ejcsVar);
            if (objJ == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objJ);
        }
        fcti fctiVar = (fcti) objJ;
        smq smqVar = (smq) fctiVar.a;
        ejcd ejcdVar = (ejcd) fctiVar.b;
        if (ejcdVar == ejcd.a) {
            return smqVar;
        }
        ejcp ejcpVar = (ejcp) this.e.get();
        ejdb ejdbVar = new ejdb(ejcpVar.f, ejcpVar.g, ejcpVar.h, ejcpVar.i);
        ejcdVar.getClass();
        Objects.toString(ejcdVar);
        String strConcat = "Features are not available, status: ".concat(ejcdVar.toString());
        int iOrdinal = ejcdVar.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            throw new ejda(strConcat, ejdbVar);
        }
        if (iOrdinal == 3) {
            throw new ejde(strConcat, null, 7, null, null, 26);
        }
        Objects.toString(ejcdVar);
        throw new IllegalArgumentException("Unexpected value, ".concat(ejcdVar.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
    
        if (r13 == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i, Integer num, fcxy fcxyVar) throws Throwable {
        ejct ejctVar;
        smq smqVar;
        Object obj;
        ejcd ejcdVar;
        if (fcxyVar instanceof ejct) {
            ejctVar = (ejct) fcxyVar;
            int i2 = ejctVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ejctVar.e = i2 - Integer.MIN_VALUE;
            } else {
                ejctVar = new ejct(this, fcxyVar);
            }
        }
        Object objC = ejctVar.c;
        Object obj2 = fcyl.a;
        int i3 = ejctVar.e;
        try {
        } catch (Throwable th) {
            ekrw ekrwVarI = this.d.i();
            ekrwVarI.X(eksq.a, "BuglePenpal");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl", "getFeatureWithStatusAndMaybeTriggerDownload", 448, "PenpalOnDeviceClientImpl.kt")).r("Failed to get feature %d", i);
            smqVar = null;
        }
        if (i3 == 0) {
            fctl.b(objC);
            ejctVar.a = i;
            ejctVar.e = 1;
            objC = m(i, num, ejctVar);
            if (objC == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = ejctVar.a;
                Object obj3 = ejctVar.b;
                fctl.b(objC);
                obj = obj3;
                Integer num2 = (Integer) objC;
                if (num2 != null && num2.intValue() == 3) {
                    this.i.add(new Integer(i));
                    ejcdVar = ejcd.a;
                } else if (num2 != null && num2.intValue() == 1) {
                    n((smq) obj, false);
                    ejcdVar = ejcd.b;
                } else if (num2 != null && num2.intValue() == 2) {
                    n((smq) obj, true);
                    ejcdVar = ejcd.b;
                } else if (num2 != null && num2.intValue() == 0) {
                    ejcdVar = ejcd.d;
                } else {
                    ekrw ekrwVarI2 = this.d.i();
                    ekrwVarI2.X(eksq.a, "BuglePenpal");
                    ekrd ekrdVar = (ekrd) ekrwVarI2.h("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl", "getFeatureWithStatusAndMaybeTriggerDownload", 476, "PenpalOnDeviceClientImpl.kt");
                    num2.getClass();
                    ekrdVar.r("Unexpected AI Feature Status, %d", num2.intValue());
                    ejcdVar = ejcd.d;
                }
                return new fcti(obj, ejcdVar);
            }
            i = ejctVar.a;
            fctl.b(objC);
        }
        smqVar = (smq) objC;
        if (smqVar == null) {
            return new fcti(null, ejcd.d);
        }
        if (this.i.contains(new Integer(i))) {
            return new fcti(smqVar, ejcd.a);
        }
        ListenableFuture listenableFutureC = h().c(smqVar);
        ejctVar.b = smqVar;
        ejctVar.a = i;
        ejctVar.e = 2;
        objC = fdxs.c(listenableFutureC, ejctVar);
        obj = smqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x016f */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
    
        if (r0 != r3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e4, code lost:
    
        if (r0 == r3) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e6, code lost:
    
        return r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v0, types: [ejcz] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00e4 -> B:37:0x00e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(List list, fcxy fcxyVar) throws Throwable {
        ejcu ejcuVar;
        ejcd ejcdVar;
        ?? arrayList;
        ?? it;
        int iIntValue;
        ejcd ejcdVar2;
        List list2;
        Object obj;
        smq smqVar;
        List list3;
        ejcd ejcdVar3;
        List list4;
        Object obj2;
        List list5;
        smq smqVar2;
        ejcd ejcdVar4;
        Object obj3;
        List list6;
        if (fcxyVar instanceof ejcu) {
            ejcuVar = (ejcu) fcxyVar;
            int i = ejcuVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejcuVar.g = i - Integer.MIN_VALUE;
            } else {
                ejcuVar = new ejcu(this, fcxyVar);
            }
        }
        Object objC = ejcuVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = ejcuVar.g;
        Integer num = null;
        int i3 = 2;
        if (i2 == 0) {
            fctl.b(objC);
            if (!fcva.ay(list)) {
                throw new IllegalArgumentException("At least 1 feature ID must be specified");
            }
            ejcdVar = ejcd.a;
            arrayList = new ArrayList();
            it = list.iterator();
            while (it.hasNext()) {
            }
            if (fcva.ay(arrayList)) {
            }
            return ejcdVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iIntValue = ejcuVar.d;
            ?? r12 = ejcuVar.c;
            obj = ejcuVar.b;
            ?? r14 = ejcuVar.a;
            ejcdVar2 = ejcuVar.h;
            fctl.b(objC);
            smqVar2 = r12;
            list5 = r14;
            Integer num2 = (Integer) objC;
            if (num2 != null && num2.intValue() == 3) {
                this.i.add(new Integer(iIntValue));
                it = obj;
                arrayList = list5;
                ejcdVar = ejcdVar2;
                num = null;
                i3 = 2;
            } else {
                if (num2 != null && num2.intValue() == 1) {
                    list5.add(smqVar2);
                    ejcdVar4 = ejcd.b;
                    obj3 = obj;
                    list6 = list5;
                    num = null;
                    i3 = 2;
                } else {
                    if (num2 == null || num2.intValue() != 2) {
                        if (num2 != null && num2.intValue() == 0) {
                            ejcdVar3 = ejcd.d;
                            list3 = list5;
                        } else {
                            ekrw ekrwVarI = this.d.i();
                            ekrwVarI.X(eksq.a, "BuglePenpal");
                            ekrd ekrdVar = (ekrd) ekrwVarI.h("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl", "getFeaturesAvailabilityInternal", 341, "PenpalOnDeviceClientImpl.kt");
                            num2.getClass();
                            ekrdVar.r("Unexpected AI Feature Status, %d", num2.intValue());
                            ejcdVar3 = ejcd.d;
                            list3 = list5;
                        }
                        arrayList = list3;
                        ejcdVar = ejcdVar3;
                        if (fcva.ay(arrayList)) {
                            n((smq) fcva.N(arrayList), false);
                        }
                        return ejcdVar;
                    }
                    ejcp ejcpVar = (ejcp) this.e.get();
                    if (ejcpVar.c()) {
                        list5.add(smqVar2);
                        if (ejcpVar != null) {
                            ejcpVar.b();
                        }
                    }
                    ejcdVar4 = ejcd.b;
                    i3 = 2;
                    obj3 = obj;
                    list6 = list5;
                    num = null;
                }
                ejcdVar = ejcdVar4;
                it = obj3;
                arrayList = list6;
            }
            while (it.hasNext()) {
                iIntValue = ((Number) it.next()).intValue();
                if (!this.i.contains(new Integer(iIntValue))) {
                    ejcuVar.h = ejcdVar;
                    ejcuVar.a = arrayList;
                    ejcuVar.b = it;
                    ejcuVar.c = num;
                    ejcuVar.d = iIntValue;
                    ejcuVar.g = 1;
                    objC = m(iIntValue, num, ejcuVar);
                    obj2 = it;
                    list4 = arrayList;
                }
            }
            if (fcva.ay(arrayList)) {
            }
            return ejcdVar;
        }
        iIntValue = ejcuVar.d;
        it = ejcuVar.b;
        arrayList = ejcuVar.a;
        ejcdVar = ejcuVar.h;
        try {
            fctl.b(objC);
            obj2 = it;
            list4 = arrayList;
        } catch (Throwable th) {
            ekrw ekrwVarI2 = this.d.i();
            ekrwVarI2.X(eksq.a, "BuglePenpal");
            ((ekrd) ((ekrd) ekrwVarI2).g(th).h("com/google/chat/smartmessaging/penpal/server/v3/PenpalOnDeviceClientImpl", "getFeaturesAvailabilityInternal", 311, "PenpalOnDeviceClientImpl.kt")).r("Failed to get feature %d", iIntValue);
            ejcdVar2 = ejcdVar;
            list2 = arrayList;
            obj = it;
            smqVar = null;
        }
        ejcdVar2 = ejcdVar;
        list2 = list4;
        obj = obj2;
        smqVar = (smq) objC;
        if (smqVar == null) {
            ejcdVar3 = ejcd.d;
            list3 = list2;
            arrayList = list3;
            ejcdVar = ejcdVar3;
            if (fcva.ay(arrayList)) {
            }
            return ejcdVar;
        }
        ListenableFuture listenableFutureC = h().c(smqVar);
        ejcuVar.h = ejcdVar2;
        ejcuVar.a = list2;
        ejcuVar.b = obj;
        ejcuVar.c = smqVar;
        ejcuVar.d = iIntValue;
        ejcuVar.g = i3;
        objC = fdxs.c(listenableFutureC, ejcuVar);
        smqVar2 = smqVar;
        list5 = list2;
    }
}
