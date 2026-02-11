package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class duvs implements ecgu {
    public final dtro a;
    private final Context b;
    private final duru c;
    private final AtomicLong d = new AtomicLong();
    private final AtomicLong e = new AtomicLong();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public duvs(Context context, duru duruVar, dtro dtroVar) {
        this.b = context;
        this.c = duruVar;
        this.a = dtroVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    @Override // defpackage.ecgu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j) {
        ConnectivityManager connectivityManager;
        boolean z;
        dtrw dtrwVar;
        try {
            connectivityManager = (ConnectivityManager) this.b.getSystemService("connectivity");
        } catch (SecurityException unused) {
            durt.g("%s: Couldn't retrieve ConnectivityManager.", "NetworkUsageMonitor");
            connectivityManager = null;
        }
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() != 1 && activeNetworkInfo.getType() != 9 && activeNetworkInfo.getType() != 17) {
                z = true;
            }
            if (z) {
                this.d.getAndAdd(j);
            } else {
                this.e.getAndAdd(j);
            }
            String str = true == z ? "wifi" : "cellular";
            dtrwVar = this.a.c;
            if (dtrwVar == null) {
                dtrwVar = dtrw.a;
            }
            durt.m("%s: Received data (%s) for fileGroup = %s, len = %d, wifiCounter = %d, cellularCounter = %d", "NetworkUsageMonitor", str, dtrwVar.c, Long.valueOf(j), Long.valueOf(this.d.get()), Long.valueOf(this.e.get()));
        }
        durt.g("%s: Fail to get network type ", "NetworkUsageMonitor");
        z = false;
        if (z) {
        }
        if (true == z) {
        }
        dtrwVar = this.a.c;
        if (dtrwVar == null) {
        }
        durt.m("%s: Received data (%s) for fileGroup = %s, len = %d, wifiCounter = %d, cellularCounter = %d", "NetworkUsageMonitor", str, dtrwVar.c, Long.valueOf(j), Long.valueOf(this.d.get()), Long.valueOf(this.e.get()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecgu
    public final void b() {
        dtrn dtrnVar = (dtrn) this.a.toBuilder();
        long andSet = this.e.getAndSet(0L);
        dtrnVar.copyOnWrite();
        dtro dtroVar = (dtro) dtrnVar.instance;
        dtroVar.b |= 16;
        dtroVar.g = andSet;
        long andSet2 = this.d.getAndSet(0L);
        dtrnVar.copyOnWrite();
        dtro dtroVar2 = (dtro) dtrnVar.instance;
        dtroVar2.b |= 32;
        dtroVar2.h = andSet2;
        eika.l(this.c.g((dtro) dtrnVar.build()), new duvr(this), eoqg.a);
    }
}
