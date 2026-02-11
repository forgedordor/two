package defpackage;

import android.accounts.Account;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class espc implements esol {
    private static final Duration c = Duration.ofMinutes(5);
    private static final Duration d = Duration.ofHours(1);
    private static final ejwc e = new ejwc(" ");
    private final esos f;
    private final diep g;
    private final eosc h = new eoqh();
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public espc(esos esosVar, diep diepVar) {
        this.f = esosVar;
        this.g = diepVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String f(Set set) {
        return "oauth2:".concat(e.b(set));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.esol
    public final eson a(esoi esoiVar, Set set) throws esom {
        ListenableFuture listenableFuture;
        eosa eosaVar;
        final espd espdVar = new espd(new Account(esoiVar.a(), "com.google"), f(set));
        Map map = this.b;
        synchronized (map) {
            listenableFuture = (ListenableFuture) map.get(espdVar);
            if (listenableFuture == null) {
                eosaVar = new eosa(new Callable() { // from class: esoz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        eson esonVarD;
                        espc espcVar = this.a;
                        espb espbVar = espdVar;
                        synchronized (espcVar.a) {
                            espcVar.e(espcVar.c(espbVar));
                            esonVarD = espcVar.d(espbVar);
                        }
                        return esonVarD;
                    }
                });
                eosaVar.b(new Runnable() { // from class: espa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        Map map2 = this.a.b;
                        espb espbVar = espdVar;
                        synchronized (map2) {
                            map2.remove(espbVar);
                        }
                    }
                }, this.h);
                map.put(espdVar, eosaVar);
                listenableFuture = eosaVar;
            } else {
                eosaVar = null;
            }
        }
        if (eosaVar != null) {
            eosaVar.run();
        }
        try {
            return (eson) listenableFuture.get();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof esom) {
                throw ((esom) cause);
            }
            throw new esom("Failed to refresh token", cause);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esol
    public final eson b(esoi esoiVar, Set set) throws esom {
        eson esonVarC;
        try {
            espd espdVar = new espd(new Account(esoiVar.a(), "com.google"), f(set));
            synchronized (this.a) {
                esonVarC = c(espdVar);
            }
            return esonVarC;
        } catch (esom e2) {
            throw e2;
        } catch (Throwable th) {
            throw new esom("Failed to get auth token", th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eson c(espb espbVar) {
        eson esonVar = (eson) this.a.get(espbVar);
        if (esonVar != null) {
            if ((r1 = esonVar.c) != null) {
                e(esonVar);
            } else {
                e(esonVar);
            }
        }
        return d(espbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eson d(espb espbVar) {
        espd espdVar = (espd) espbVar;
        esos esosVar = this.f;
        Account account = espdVar.a;
        String str = espdVar.b;
        Map map = this.a;
        eson esonVarA = esosVar.a(account, str);
        map.put(espbVar, esonVarA);
        return esonVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(eson esonVar) {
        this.f.b(esonVar.a);
    }
}
