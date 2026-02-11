package defpackage;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehfw implements ehdm {
    final /* synthetic */ ehey a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehfw(ehey eheyVar) {
        this.a = eheyVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.ehdm
    public final ehds a(String str, String str2) throws IOException {
        ehgf ehgfVar;
        ehey eheyVar = this.a;
        ehff ehffVar = eheyVar.c;
        Map map = eheyVar.b;
        String strA = ehffVar.a(str);
        Object obj = map.get(strA);
        obj.getClass();
        final ehhv ehhvVar = (ehhv) obj;
        try {
            egpe egpeVar = ehhvVar.v;
            Boolean bool = null;
            if (egpeVar.e()) {
                ehgfVar = (ehgf) eork.q(egpeVar.c());
            } else {
                eieu eieuVarH = eiiy.h("Blocking for: " + ehhvVar.w);
                try {
                    ehgf ehgfVar2 = (ehgf) ehhvVar.m.b(new eooy() { // from class: ehhh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooy
                        public final ListenableFuture a() {
                            return ehhvVar.v.c();
                        }
                    });
                    fczl.a(eieuVarH, null);
                    ehgfVar = ehgfVar2;
                } finally {
                }
            }
            ehgfVar.getClass();
            ehds ehdsVarA = ehgfVar.a(str2, new fdap() { // from class: ehgn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
                /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
                /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
                /* JADX WARN: Type inference failed for: r4v9, types: [ehea, java.lang.Object] */
                @Override // defpackage.fdap
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj2) {
                    String str3;
                    ListenableFuture listenableFutureI;
                    ehhr ehhrVar = (ehhr) obj2;
                    ehhrVar.getClass();
                    ehhv ehhvVar2 = ehhvVar;
                    try {
                        str3 = (String) ehhvVar2.u.invoke();
                    } catch (dqmm e) {
                        Log.e("MendelPackageState", "Getting account name to commit for " + ehhvVar2.l + " would block", e);
                        str3 = null;
                        if (str3 != null) {
                        }
                        ehho.a(listenableFutureI, "Failed to commit to config");
                        ehhvVar2.k.a.add(ehhvVar2.l);
                        if (Math.abs(ehhvVar2.c.f().toEpochMilli() - ehhrVar.c) > TimeUnit.DAYS.toMillis(1L)) {
                        }
                        ehhvVar2.w.getClass();
                        return fctx.a;
                    } catch (Throwable th) {
                        Log.e("MendelPackageState", "Failed to get account name to commit for ".concat(ehhvVar2.l), th);
                        str3 = null;
                        if (str3 != null) {
                        }
                        ehho.a(listenableFutureI, "Failed to commit to config");
                        ehhvVar2.k.a.add(ehhvVar2.l);
                        if (Math.abs(ehhvVar2.c.f().toEpochMilli() - ehhrVar.c) > TimeUnit.DAYS.toMillis(1L)) {
                        }
                        ehhvVar2.w.getClass();
                        return fctx.a;
                    }
                    if (str3 != null) {
                        listenableFutureI = ehhvVar2.s.b().a(str3, ehhrVar.b, ehhrVar.d);
                    } else {
                        listenableFutureI = eork.i(null);
                    }
                    ehho.a(listenableFutureI, "Failed to commit to config");
                    ehhvVar2.k.a.add(ehhvVar2.l);
                    if (Math.abs(ehhvVar2.c.f().toEpochMilli() - ehhrVar.c) > TimeUnit.DAYS.toMillis(1L)) {
                        ehho.a(eork.n(eiid.c(ehhvVar2.t), ehhvVar2.b), "Failed to fetch after encountering old config");
                    }
                    ehhvVar2.w.getClass();
                    return fctx.a;
                }
            });
            ejwi ejwiVar = eheyVar.a;
            if (!ejwiVar.g()) {
                return ehdsVarA;
            }
            Object obj2 = eheyVar.b.get(strA);
            obj2.getClass();
            ehhv ehhvVar2 = (ehhv) obj2;
            dzxt dzxtVar = (dzxt) ejwiVar.c();
            String str3 = ehhvVar2.w;
            fcsu fcsuVar = ehhvVar2.o;
            Uri uriA = dzyc.a(str3);
            final ehds ehdsVarA2 = ((ehdt) fcsuVar.b()).a(str2);
            if (ehdsVarA2 == null) {
                throw new IllegalArgumentException("No known flag " + str2 + ", known flags: " + ((ehdt) fcsuVar.b()).b());
            }
            final String strA2 = dzxtVar.a(uriA, null, null, str2);
            if (strA2 != null) {
                int i = ehdsVarA2.b - 1;
                if (i == 0) {
                    return ehdr.c(Long.parseLong(strA2));
                }
                if (i == 1) {
                    if (deve.c.matcher(strA2).matches()) {
                        bool = true;
                    } else if (deve.d.matcher(strA2).matches()) {
                        bool = false;
                    }
                    return ehdr.a(bool != null ? bool.booleanValue() : ehdsVarA2.e());
                }
                if (i == 2) {
                    return ehdr.b(Double.parseDouble(strA2));
                }
                if (i == 3) {
                    return ehdr.e(strA2);
                }
                if (i == 4) {
                    return new ehds(new fdae() { // from class: eheq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return evqs.x(Base64.decode(strA2, 3));
                        }
                    }, 5);
                }
                try {
                    fdae fdaeVar = new fdae() { // from class: eher
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            Object objH = ehdsVarA2.c().getParserForType().h(Base64.decode(strA2, 3));
                            objH.getClass();
                            return objH;
                        }
                    };
                    evuh evuhVar = ehdsVarA2.a;
                    evuhVar.getClass();
                    return ehdr.d(fdaeVar, evuhVar);
                } catch (evtj unused) {
                }
            }
            return ehdsVarA2;
        } catch (ExecutionException e) {
            throw new RuntimeException(e.getCause());
        }
    }
}
