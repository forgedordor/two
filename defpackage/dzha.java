package defpackage;

import android.os.Process;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzha implements dzhb {
    public dzgh a;
    public final diep b;
    public final fcsu c;
    public final dzgv d;
    private final Executor e;
    private final Executor f;
    private final Set g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzha(Executor executor, Set set, dzgv dzgvVar, diep diepVar, fcsu fcsuVar) {
        this.e = executor;
        this.d = dzgvVar;
        this.f = new eoss(executor);
        this.g = set;
        this.b = diepVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzgx
    public final ListenableFuture a(final dzgw dzgwVar) {
        return eork.l(new Runnable() { // from class: dzgz
            /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() throws IOException {
                dzha dzhaVar = this.a;
                boolean z = true;
                if (dzhaVar.a == null) {
                    boolean zBooleanValue = ((Boolean) dzhaVar.c.b()).booleanValue();
                    dzgh dzghVar = (dzgh) dzgs.a.createBuilder();
                    if (zBooleanValue) {
                        long jMyPid = Process.myPid();
                        dzghVar.copyOnWrite();
                        dzgs dzgsVar = (dzgs) dzghVar.instance;
                        dzgsVar.b |= 1;
                        dzgsVar.c = jMyPid;
                        evvp evvpVarC = evxc.c(dzhaVar.b.f().toEpochMilli());
                        dzghVar.copyOnWrite();
                        dzgs dzgsVar2 = (dzgs) dzghVar.instance;
                        evvpVarC.getClass();
                        dzgsVar2.d = evvpVarC;
                        dzgsVar2.b |= 2;
                    }
                    dzhaVar.a = dzghVar;
                }
                if (dzgwVar.a(dzhaVar.a)) {
                    dzgv dzgvVar = dzhaVar.d;
                    dzgs dzgsVar3 = (dzgs) dzhaVar.a.build();
                    int i = dzgsVar3.b;
                    if ((i & 1) == 0 || (i & 2) == 0 || dzgsVar3.c < 0) {
                        ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecordWriterImpl", "write", 39, "FlightRecordWriterImpl.java")).q("Invalid FlightRecord");
                        z = false;
                    } else {
                        evvp evvpVar = dzgsVar3.d;
                        if (evvpVar == null) {
                            evvpVar = evvp.a;
                        }
                        if (evvpVar.b >= 0) {
                            File file = new File(dzgvVar.a.getFilesDir(), "flight_records");
                            if (file.exists() || file.mkdirs()) {
                                Locale locale = Locale.US;
                                Long lValueOf = Long.valueOf(dzgsVar3.c);
                                evvp evvpVar2 = dzgsVar3.d;
                                if (evvpVar2 == null) {
                                    evvpVar2 = evvp.a;
                                }
                                File file2 = new File(file, String.format(locale, "%d_%s", lValueOf, Long.valueOf(evvpVar2.b)));
                                try {
                                    Set set = dzgvVar.b;
                                    if (!set.contains(file2) && file2.exists()) {
                                        ekrd ekrdVar = (ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecordWriterImpl", "write", 55, "FlightRecordWriterImpl.java");
                                        dziq dziqVar = new dziq(dzgsVar3.c);
                                        evvp evvpVar3 = dzgsVar3.d;
                                        if (evvpVar3 == null) {
                                            evvpVar3 = evvp.a;
                                        }
                                        ekrdVar.D("File with pid %s and start time %s already exists, overwriting the previous record", dziqVar, new dziq(evvpVar3.b));
                                    }
                                    if (!file2.exists()) {
                                        file2.createNewFile();
                                        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecordWriterImpl", "write", 64, "FlightRecordWriterImpl.java")).q("Created new file successfully");
                                        set.add(file2);
                                    }
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        dzgsVar3.writeTo(fileOutputStream);
                                        fileOutputStream.close();
                                        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecordWriterImpl", "write", 71, "FlightRecordWriterImpl.java")).q("Write successful");
                                    } finally {
                                    }
                                } catch (IOException e) {
                                    ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(e)).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecordWriterImpl", "write", 'J', "FlightRecordWriterImpl.java")).q("Failed to write FlightRecord to file");
                                }
                            } else {
                                ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecordWriterImpl", "write", 46, "FlightRecordWriterImpl.java")).q("Failed to create flight records directory");
                            }
                        }
                        z = false;
                    }
                    if (z) {
                        ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecorderImpl", "submitMutation", 93, "FlightRecorderImpl.java")).q("Successfully wrote flight record to disk");
                    } else {
                        ((ekrd) ((ekrd) dzfq.a.j()).h("com/google/android/libraries/performance/primes/flightrecorder/FlightRecorderImpl", "submitMutation", 95, "FlightRecorderImpl.java")).q("Failed to write flight record to disk");
                    }
                }
            }
        }, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzhb
    public final void b() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            eooq.g(((dzhg) it.next()).a(), new eooz() { // from class: dzgy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    return this.a.a((dzgw) obj);
                }
            }, this.e);
        }
    }
}
