package defpackage;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import com.android.vcard.VCardConfig;
import com.google.common.util.concurrent.ListenableFuture;
import j$.lang.Iterable$EL;
import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ehtg<T> extends BroadcastReceiver implements ehsz {
    public static final ekrg a = ekrg.c("com/google/apps/tiktok/receiver/IntentFilterAcledReceiver");
    public diep b;
    public long c;
    public eosd d;
    private final Class e;
    private final boolean f;
    private fcsu g;

    /* compiled from: PG */
    public interface a {
        diep dA();

        eosd eP();

        eiby ey();

        fcsu gw();

        void iV();

        void iW();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ehtg(Class cls, boolean z) {
        this.e = cls;
        this.f = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ehti a(Object obj) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehsz
    public final /* synthetic */ long b() {
        return -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehsz
    public final /* synthetic */ long c() {
        return -1L;
    }

    protected abstract ListenableFuture d(Context context, Intent intent, Class cls);

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b9, code lost:
    
        r0 = r14.getPackageManager();
        r8 = defpackage.ebsx.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01bf, code lost:
    
        monitor-enter(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01c2, code lost:
    
        if (defpackage.ebsx.b != null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01c4, code lost:
    
        r9 = new android.content.Intent();
        r9.setPackage(r14.getPackageName());
        defpackage.ebsx.b = r0.queryBroadcastReceivers(r9, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01d6, code lost:
    
        r0 = defpackage.ebsx.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01d8, code lost:
    
        monitor-exit(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d9, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01e1, code lost:
    
        if (r0.hasNext() == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01f1, code lost:
    
        if (r4.equals(((android.content.pm.ResolveInfo) r0.next()).activityInfo.name) != false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f9, code lost:
    
        throw new defpackage.ebsw(r15);
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, final Intent intent) throws ebsw {
        ResolveInfo resolveInfo;
        String name;
        eifp eifpVar;
        String str;
        if (context.getApplicationContext().getClass() == Application.class && (str = context.getApplicationInfo().className) != null && !Application.class.getName().equals(str)) {
            Log.e("BroadcastError", "While attempting to launch " + getClass().getName() + " the Application class " + str + " was not created. This is known to happen with backup/restore operations. To avoid breaking an in-progress restore, this broadcast will be dropped and not processed.");
            return;
        }
        a aVar = (a) ehli.a(context, a.class);
        diep diepVarDA = aVar.dA();
        this.b = diepVarDA;
        this.c = diepVarDA.e().toMillis();
        this.d = aVar.eP();
        this.g = aVar.gw();
        aVar.iW();
        eiez eiezVar = eiey.a;
        aVar.iV();
        try {
            intent.hasExtra("foo");
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(new Intent(context, getClass()), 786432);
            final eifn eifnVarF = null;
            ResolveInfo resolveInfo2 = listQueryBroadcastReceivers.isEmpty() ? null : listQueryBroadcastReceivers.get(0);
            if (this.f && resolveInfo2 != null && resolveInfo2.activityInfo.exported) {
                ((ekrd) ((ekrd) a.i()).h("com/google/apps/tiktok/receiver/IntentFilterAcledReceiver", "onReceive", 130, "IntentFilterAcledReceiver.java")).t("Account receivers should not handle events from external broadcasts. %s", getClass());
                return;
            }
            try {
                String name2 = getClass().getName();
                if (resolveInfo2 == null) {
                    resolveInfo = null;
                } else {
                    if (!name2.equals(resolveInfo2.activityInfo.name)) {
                        throw new IllegalArgumentException("ResolveInfo did not match receiver name: " + String.valueOf(getClass()) + " != " + resolveInfo2.activityInfo.name);
                    }
                    resolveInfo = resolveInfo2;
                }
                if (resolveInfo != null && resolveInfo.activityInfo.exported) {
                    PackageManager packageManager = context.getPackageManager();
                    Intent intentCloneFilter = intent.setComponent(null).cloneFilter();
                    intentCloneFilter.setSelector(null);
                    intentCloneFilter.setPackage(context.getPackageName());
                    Iterator<ResolveInfo> it = packageManager.queryBroadcastReceivers(intentCloneFilter, Build.VERSION.SDK_INT >= 29 ? 269221952 : 786496).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ResolveInfo next = it.next();
                        if (name2.equals(next.activityInfo.name)) {
                            IntentFilter intentFilter = next.filter;
                            intentFilter.getClass();
                            if (!intentFilter.matchAction(intent.getAction())) {
                                throw new ebsw(intent);
                            }
                            if (intentFilter.matchCategories(intent.getCategories()) != null) {
                                throw new ebsw(intent);
                            }
                            String type = intent.getType();
                            int iMatchData = intentFilter.matchData(type, intent.getScheme(), intent.getData());
                            if (iMatchData == -2) {
                                throw new ebsw(intent);
                            }
                            if (iMatchData == -1) {
                                if (type != null) {
                                    throw new ebsw(intent);
                                }
                                int iMatchData2 = intentFilter.matchData(intent.resolveType(context), intent.getScheme(), intent.getData());
                                if (iMatchData2 == -1 || iMatchData2 == -2) {
                                    throw new ebsw(intent);
                                }
                            }
                        }
                    }
                }
                try {
                    eiby eibyVarEy = aVar.ey();
                    context.getClass();
                    intent.getClass();
                    if (resolveInfo2 != null) {
                        name = getClass().getName();
                        name.getClass();
                    } else {
                        name = "anonymous";
                    }
                    String str2 = "Broadcast to " + name + (intent.getAction() != null ? " ".concat(String.valueOf(intent.getAction())) : "");
                    long j = eiid.a;
                    eifn eifnVarR = eiid.r(intent);
                    if (eifnVarR != null) {
                        final eifn eifnVarG = eidc.g(eifnVarR);
                        final eifp eifpVarA = eiby.a(str2);
                        eifpVar = new eifp() { // from class: eibv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                eifpVarA.close();
                                eidc.g(eifnVarG);
                            }
                        };
                    } else {
                        if (ecem.g() && !eidc.v()) {
                            eifnVarF = eidc.f();
                        }
                        if (eifnVarF != null) {
                            eidc.g(eifnVarF);
                            final eifp eifpVarA2 = eiby.a(str2);
                            eifpVar = new eifp() { // from class: eibw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
                                public final void close() {
                                    eifpVarA2.close();
                                    eifnVarF.close();
                                }
                            };
                        } else {
                            final eieh eiehVarF = eibyVarEy.a.f("", "", 0, str2, eiey.a);
                            eifpVar = new eifp() { // from class: eibx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eifp, java.io.Closeable, java.lang.AutoCloseable
                                public final void close() {
                                    eiehVarF.close();
                                }
                            };
                        }
                    }
                    try {
                        isOrderedBroadcast();
                        eieu eieuVarK = eiiy.k("getEntryPoint");
                        try {
                            ListenableFuture listenableFutureD = d(context, intent, this.e);
                            eieuVarK.b(listenableFutureD);
                            eieuVarK.close();
                            getResultCode();
                            eieu eieuVarJ = eiiy.j("handleBroadcast", eiezVar);
                            try {
                                Iterable$EL.forEach((Set) ((eyig) this.g).a, new Consumer() { // from class: ehtc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj) {
                                        ((ehsy) obj).a();
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                final ListenableFuture listenableFutureG = eooq.g(listenableFutureD, eiid.d(new eooz() { // from class: ehtd
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj) {
                                        long jC;
                                        ehtg ehtgVar = this.a;
                                        ehti ehtiVarA = ehtgVar.a(obj);
                                        Intent intent2 = intent;
                                        ListenableFuture listenableFutureA = ehtiVarA.a(intent2);
                                        listenableFutureA.getClass();
                                        if (ehtiVarA instanceof ehsz) {
                                            ehsz ehszVar = (ehsz) ehtiVarA;
                                            jC = (intent2.getFlags() & VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES) != 0 ? ehszVar.c() : ehszVar.b();
                                        } else {
                                            jC = -1;
                                        }
                                        if (jC <= 0) {
                                            return listenableFutureA;
                                        }
                                        return eika.f(eork.p(listenableFutureA, jC - (ehtgVar.b.e().toMillis() - ehtgVar.c), TimeUnit.MILLISECONDS, ehtgVar.d), TimeoutException.class, new eooz() { // from class: ehtf
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj2) {
                                                ((ekrd) ((ekrd) ((ekrd) ehtg.a.i()).g((TimeoutException) obj2)).h("com/google/apps/tiktok/receiver/IntentFilterAcledReceiver", "maybeAddTimeout", 336, "IntentFilterAcledReceiver.java")).q("Receiver future timed out. Cancelling and returning due to HasReceiverTimeout.");
                                                return eork.g();
                                            }
                                        }, eoqg.a);
                                    }
                                }), eoqg.a);
                                eieuVarJ.b(listenableFutureG);
                                eieuVarJ.close();
                                if (!listenableFutureG.isDone()) {
                                    final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
                                    pendingResultGoAsync.getClass();
                                    listenableFutureG.b(eiid.k(new Runnable() { // from class: ehte
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            pendingResultGoAsync.finish();
                                        }
                                    }), eoqg.a);
                                }
                                listenableFutureG.b(eiid.k(new Runnable() { // from class: ehta
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final ListenableFuture listenableFuture = listenableFutureG;
                                        if (listenableFuture.isCancelled()) {
                                            return;
                                        }
                                        ecem.e(eiid.k(new Runnable() { // from class: ehtb
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    eork.q(listenableFuture);
                                                } catch (ExecutionException e) {
                                                    if (e.getCause() instanceof egdj) {
                                                        ((ekrd) ((ekrd) ((ekrd) ehtg.a.i()).g(e)).h("com/google/apps/tiktok/receiver/IntentFilterAcledReceiver", "crashOnException", (char) 302, "IntentFilterAcledReceiver.java")).q("Got unexpected accountId. Was the account removed?");
                                                    } else {
                                                        if (!(e.getCause() instanceof TimeoutException)) {
                                                            eiip.k(e.getCause());
                                                            return;
                                                        }
                                                        Throwable cause = e.getCause();
                                                        int i = eiip.a;
                                                        eict.b(cause);
                                                        throw eiip.b(cause);
                                                    }
                                                } catch (Throwable th) {
                                                    eiip.k(th);
                                                }
                                            }
                                        }));
                                    }
                                }), eoqg.a);
                                eifpVar.close();
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    ejxy.e(th);
                    throw new RuntimeException(th);
                }
            } catch (ebsw e) {
                ((ekrd) ((ekrd) ((ekrd) a.i()).g(e)).h("com/google/apps/tiktok/receiver/IntentFilterAcledReceiver", "onReceive", 138, "IntentFilterAcledReceiver.java")).t("Got unexpected intent: %s", intent);
            }
        } catch (Throwable th2) {
            ((ekrd) ((ekrd) ((ekrd) a.i()).g(th2)).h("com/google/apps/tiktok/receiver/IntentFilterAcledReceiver", "onReceive", 'z', "IntentFilterAcledReceiver.java")).q("Got invalid intent");
        }
    }
}
