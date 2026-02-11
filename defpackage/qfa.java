package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qfa {
    public final qjn a;
    public final Context b;
    public final String c;
    public final pzd d;
    public final WorkDatabase e;
    public final qjo f;
    public final qid g;
    public final String h;
    public final qmg i;
    public final fdlt j;
    private final qcd k;
    private final qhx l;
    private final List m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qfa(qep qepVar) {
        qjn qjnVar = qepVar.d;
        this.a = qjnVar;
        this.b = qepVar.f;
        String str = qjnVar.c;
        this.c = str;
        this.k = qepVar.g;
        this.i = qepVar.h;
        this.d = qepVar.a;
        this.l = qepVar.b;
        WorkDatabase workDatabase = qepVar.c;
        this.e = workDatabase;
        this.f = workDatabase.D();
        this.g = workDatabase.x();
        List list = qepVar.e;
        this.m = list;
        this.h = "Work [ id=" + str + ", tags={ " + fcva.aF(list, ",", null, null, null, 62) + " } ]";
        this.j = new fdlt(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final qiw a() {
        return qkl.a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        qex qexVar;
        qac qacVar;
        pzs pzsVarA;
        if (fcxyVar instanceof qex) {
            qexVar = (qex) fcxyVar;
            int i = qexVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                qexVar.c = i - Integer.MIN_VALUE;
            } else {
                qexVar = new qex(this, fcxyVar);
            }
        }
        Object objA = qexVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = qexVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                qjn qjnVar = this.a;
                boolean zC = plm.c();
                String str = qjnVar.z;
                if (zC && str != null) {
                    int iHashCode = qjnVar.hashCode();
                    if (Build.VERSION.SDK_INT >= 29) {
                        Trace.beginAsyncSection(plm.e(str), iHashCode);
                    } else {
                        String strE = plm.e(str);
                        try {
                            if (plm.b == null) {
                                plm.b = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                            }
                            Method method = plm.b;
                            if (method == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            method.invoke(null, Long.valueOf(plm.a), strE, Integer.valueOf(iHashCode));
                        } catch (Exception e) {
                            plm.d("asyncTraceBegin", e);
                        }
                    }
                }
                Boolean bool = (Boolean) this.e.f(new Callable() { // from class: qen
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        qjn qjnVar2 = this.a.a;
                        if (qjnVar2.d != qbo.a) {
                            qas.c().a(qfc.a, String.valueOf(qjnVar2.e).concat(" is not in ENQUEUED state. Nothing more to do"));
                            return true;
                        }
                        if ((!qjnVar2.f() && !qjnVar2.e()) || System.currentTimeMillis() >= qjnVar2.a()) {
                            return false;
                        }
                        qas.c().a(qfc.a, "Delaying execution for " + qjnVar2.e + " because it is being executed before schedule.");
                        return true;
                    }
                });
                bool.getClass();
                if (!bool.booleanValue()) {
                    if (qjnVar.f()) {
                        pzsVarA = qjnVar.g;
                    } else {
                        String str2 = qjnVar.f;
                        str2.getClass();
                        String str3 = qad.a;
                        try {
                            Object objNewInstance = Class.forName(str2).getDeclaredConstructor(null).newInstance(null);
                            objNewInstance.getClass();
                            qacVar = (qac) objNewInstance;
                        } catch (Exception e2) {
                            qas.c();
                            Log.e(qad.a, "Trouble instantiating ".concat(str2), e2);
                            qacVar = null;
                        }
                        if (qacVar == null) {
                            String str4 = qfc.a;
                            qas.c();
                            Log.e(str4, "Could not create Input Merger ".concat(String.valueOf(this.a.f)));
                            return new qeq(null);
                        }
                        List listB = fcva.b(this.a.g);
                        qjo qjoVar = this.f;
                        String str5 = this.c;
                        pff pffVarA = pff.a("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
                        pffVarA.g(1, str5);
                        pex pexVar = ((qkk) qjoVar).a;
                        pexVar.m();
                        Cursor cursorA = phn.a(pexVar, pffVarA, false);
                        try {
                            ArrayList arrayList = new ArrayList(cursorA.getCount());
                            while (cursorA.moveToNext()) {
                                arrayList.add(pzs.c(cursorA.getBlob(0)));
                            }
                            cursorA.close();
                            pffVarA.j();
                            pzsVarA = qacVar.a(fcva.ah(listB, arrayList));
                        } catch (Throwable th) {
                            cursorA.close();
                            pffVarA.j();
                            throw th;
                        }
                    }
                    pzs pzsVar = pzsVarA;
                    String str6 = this.c;
                    List list = this.m;
                    qcd qcdVar = this.k;
                    qjn qjnVar2 = this.a;
                    pzd pzdVar = this.d;
                    qmg qmgVar = this.i;
                    UUID uuidFromString = UUID.fromString(str6);
                    int i3 = qjnVar2.m;
                    int i4 = qmb.a;
                    qma qmaVar = new qma(this.e, this.l, qmgVar);
                    qbx qbxVar = pzdVar.d;
                    WorkerParameters workerParameters = new WorkerParameters(uuidFromString, pzsVar, list, qcdVar, i3, pzdVar.a, pzdVar.b, qmgVar, qbxVar, qmaVar);
                    try {
                        qaq qaqVarB = qbxVar.b(this.b, qjnVar2.e, workerParameters);
                        qaqVarB.d = true;
                        fcyf fcyfVar = qexVar.u().get(fdlr.c);
                        fcyfVar.getClass();
                        fdlr fdlrVar = (fdlr) fcyfVar;
                        fdlrVar.hK(new qey(qaqVarB, zC, str, this));
                        Object objF = this.e.f(new Callable() { // from class: qeo
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                boolean z;
                                qfa qfaVar = this.a;
                                qjo qjoVar2 = qfaVar.f;
                                String str7 = qfaVar.c;
                                if (qjoVar2.a(str7) == qbo.a) {
                                    qjoVar2.m(qbo.b, str7);
                                    qkk qkkVar = (qkk) qjoVar2;
                                    pex pexVar2 = qkkVar.a;
                                    pexVar2.m();
                                    pkl pklVarD = qkkVar.f.d();
                                    z = true;
                                    pklVarD.g(1, str7);
                                    try {
                                        pexVar2.n();
                                        try {
                                            pklVarD.a();
                                            pexVar2.q();
                                            qkkVar.f.f(pklVarD);
                                            qjoVar2.j(str7, -256);
                                        } finally {
                                            ((qkk) qjoVar2).a.o();
                                        }
                                    } catch (Throwable th2) {
                                        qkkVar.f.f(pklVarD);
                                        throw th2;
                                    }
                                } else {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                            }
                        });
                        objF.getClass();
                        if (((Boolean) objF).booleanValue() && !fdlrVar.x()) {
                            qab qabVar = workerParameters.i;
                            Executor executor = this.i.d;
                            executor.getClass();
                            fdjq fdjqVarB = fdli.b(executor);
                            qez qezVar = new qez(this, qaqVarB, qabVar, null);
                            qexVar.c = 1;
                            objA = fdin.a(fdjqVarB, qezVar, qexVar);
                            if (objA == fcylVar) {
                                return fcylVar;
                            }
                        }
                    } catch (Throwable unused) {
                        String str7 = qfc.a;
                        qas.c();
                        Log.e(str7, "Could not create Worker ".concat(String.valueOf(this.a.e)));
                        return new qeq(null);
                    }
                }
                return new qes((byte[]) null);
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            qap qapVar = (qap) objA;
            qapVar.getClass();
            return new qer(qapVar);
        } catch (CancellationException e3) {
            String str8 = qfc.a;
            qas.c();
            Log.i(str8, this.h.concat(" was cancelled"), e3);
            throw e3;
        } catch (Throwable th2) {
            String str9 = qfc.a;
            qas.c();
            Log.e(str9, this.h.concat(" failed because it threw an exception/error"), th2);
            return new qeq(null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        qjo qjoVar = this.f;
        qbo qboVar = qbo.a;
        String str = this.c;
        qjoVar.m(qboVar, str);
        qjoVar.h(str, System.currentTimeMillis());
        qjoVar.g(str, this.a.x);
        qjoVar.l(str, -1L);
        qjoVar.j(str, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        qjo qjoVar = this.f;
        String str = this.c;
        qjoVar.h(str, System.currentTimeMillis());
        qjoVar.m(qbo.a, str);
        qkk qkkVar = (qkk) qjoVar;
        pex pexVar = qkkVar.a;
        pexVar.m();
        pkl pklVarD = qkkVar.g.d();
        pklVarD.g(1, str);
        try {
            pexVar.n();
            try {
                pklVarD.a();
                pexVar.q();
                qkkVar.g.f(pklVarD);
                qjoVar.g(str, this.a.x);
                pex pexVar2 = qkkVar.a;
                pexVar2.m();
                pkl pklVarD2 = qkkVar.e.d();
                pklVarD2.g(1, str);
                try {
                    pexVar2.n();
                    try {
                        pklVarD2.a();
                        pexVar2.q();
                        qkkVar.e.f(pklVarD2);
                        qjoVar.l(str, -1L);
                    } finally {
                    }
                } catch (Throwable th) {
                    qkkVar.e.f(pklVarD2);
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            qkkVar.g.f(pklVarD);
            throw th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(qap qapVar) {
        String str = this.c;
        List listI = fcva.i(str);
        while (!listI.isEmpty()) {
            String str2 = (String) fcva.u(listI);
            qjo qjoVar = this.f;
            if (qjoVar.a(str2) != qbo.f) {
                qjoVar.m(qbo.d, str2);
            }
            listI.addAll(this.g.a(str2));
        }
        pzs pzsVar = ((qam) qapVar).a;
        pzsVar.getClass();
        qjo qjoVar2 = this.f;
        qjoVar2.g(str, this.a.x);
        qjoVar2.i(str, pzsVar);
    }
}
