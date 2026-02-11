package defpackage;

import android.database.Cursor;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qew extends fcyz implements fdat {
    int a;
    final /* synthetic */ qfa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qew(qfa qfaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = qfaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((qew) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        final qet qeqVar;
        fcyl fcylVar = fcyl.a;
        try {
            if (this.a != 0) {
                fctl.b(obj);
            } else {
                fctl.b(obj);
                qfa qfaVar = this.b;
                fdlt fdltVar = qfaVar.j;
                qev qevVar = new qev(qfaVar, null);
                this.a = 1;
                obj = fdin.a(fdltVar, qevVar, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
            }
            qeqVar = (qet) obj;
        } catch (qei e) {
            qeqVar = new qes(e.a);
        } catch (CancellationException unused) {
            qeqVar = new qeq(null);
        } catch (Throwable th) {
            String str = qfc.a;
            qas.c();
            Log.e(str, "Unexpected error in WorkerWrapper", th);
            qeqVar = new qeq(null);
        }
        final qfa qfaVar2 = this.b;
        Object objF = qfaVar2.e.f(new Callable() { // from class: qeu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0119  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() throws IOException {
                qfa qfaVar3 = qfaVar2;
                qet qetVar = qeqVar;
                boolean z = true;
                if (qetVar instanceof qer) {
                    qap qapVar = ((qer) qetVar).a;
                    qjo qjoVar = qfaVar3.f;
                    String str2 = qfaVar3.c;
                    WorkDatabase workDatabase = qfaVar3.e;
                    qbo qboVarA = qjoVar.a(str2);
                    workDatabase.C().a(str2);
                    if (qboVarA != null) {
                        if (qboVarA == qbo.b) {
                            if (qapVar instanceof qao) {
                                String str3 = qfc.a;
                                qas.c();
                                Log.i(str3, "Worker result SUCCESS for ".concat(qfaVar3.h));
                                if (qfaVar3.a.f()) {
                                    qfaVar3.d();
                                } else {
                                    qjoVar.m(qbo.c, str2);
                                    pzs pzsVar = ((qao) qapVar).a;
                                    pzsVar.getClass();
                                    qjoVar.i(str2, pzsVar);
                                    qid qidVar = qfaVar3.g;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    for (String str4 : qidVar.a(str2)) {
                                        if (qjoVar.a(str4) == qbo.e) {
                                            pff pffVarA = pff.a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
                                            pffVarA.g(1, str4);
                                            pex pexVar = ((qif) qidVar).a;
                                            pexVar.m();
                                            Cursor cursorA = phn.a(pexVar, pffVarA, false);
                                            try {
                                                if (cursorA.moveToFirst() && cursorA.getInt(0) != 0) {
                                                    String strValueOf = String.valueOf(str4);
                                                    qas.c();
                                                    Log.i(str3, "Setting status to enqueued for ".concat(strValueOf));
                                                    qjoVar.m(qbo.a, str4);
                                                    qjoVar.h(str4, jCurrentTimeMillis);
                                                }
                                            } finally {
                                                cursorA.close();
                                                pffVarA.j();
                                            }
                                        }
                                    }
                                }
                            } else if (qapVar instanceof qan) {
                                String str5 = qfc.a;
                                qas.c();
                                Log.i(str5, "Worker result RETRY for ".concat(qfaVar3.h));
                                qfaVar3.c(-256);
                            } else {
                                String str6 = qfc.a;
                                qas.c();
                                Log.i(str6, "Worker result FAILURE for ".concat(qfaVar3.h));
                                if (qfaVar3.a.f()) {
                                    qfaVar3.d();
                                } else {
                                    qfaVar3.e(qapVar);
                                }
                            }
                            z = false;
                        } else if (qboVarA.a()) {
                            z = false;
                        } else {
                            qfaVar3.c(-512);
                        }
                    }
                } else {
                    if (qetVar instanceof qeq) {
                        qfaVar3.e(((qeq) qetVar).a);
                    } else {
                        if (!(qetVar instanceof qes)) {
                            throw new fctg();
                        }
                        int i = ((qes) qetVar).a;
                        qjn qjnVar = qfaVar3.a;
                        if (fdbq.f(qjnVar.A, true)) {
                            String str7 = qfc.a;
                            qas.c().a(str7, "Worker " + qjnVar.e + " was interrupted. Backing off.");
                            qfaVar3.c(i);
                        } else {
                            qjo qjoVar2 = qfaVar3.f;
                            String str8 = qfaVar3.c;
                            qbo qboVarA2 = qjoVar2.a(str8);
                            if (qboVarA2 == null || qboVarA2.a()) {
                                String str9 = qfc.a;
                                qas.c().a(str9, "Status for " + str8 + " is " + qboVarA2 + " ; not doing any work");
                            } else {
                                String str10 = qfc.a;
                                qas.c().a(str10, "Status for " + str8 + " is " + qboVarA2 + "; not doing any work and rescheduling for later execution");
                                qjoVar2.m(qbo.a, str8);
                                qjoVar2.j(str8, i);
                                qjoVar2.l(str8, -1L);
                            }
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        objF.getClass();
        return objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new qew(this.b, fcxyVar);
    }
}
