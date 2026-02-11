package defpackage;

import com.google.android.apps.messaging.ui.debug.DebugContactsSyncReceiver;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwzy extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ DebugContactsSyncReceiver d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwzy(DebugContactsSyncReceiver debugContactsSyncReceiver, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = debugContactsSyncReceiver;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cwzy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v23, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0088, code lost:
    
        if (r9 != r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c2, code lost:
    
        if (r9 != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x014c, code lost:
    
        if (r9.d(r1, r8) == r0) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c2 -> B:29:0x00c4). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            String[] strArr = bnfe.a;
            bnet bnetVar = new bnet();
            bnetVar.e();
            bnetVar.f("processBroadcast");
            bnetVar.d();
            DebugContactsSyncReceiver debugContactsSyncReceiver = this.d;
            fcsu fcsuVar = debugContactsSyncReceiver.c;
            if (fcsuVar == null) {
                fdbq.c("clock");
                fcsuVar = null;
            }
            final evvp evvpVarC = evxc.c(((cogw) fcsuVar.b()).f().toEpochMilli());
            cmfo cmfoVar = (cmfo) debugContactsSyncReceiver.g().b();
            fdap fdapVar = new fdap() { // from class: cwzw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    avde avdeVar = (avde) obj3;
                    avda avdaVar = (avda) avdeVar.toBuilder();
                    avdd avddVar = avdeVar.d;
                    if (avddVar == null) {
                        avddVar = avdd.a;
                    }
                    evvp evvpVar = evvpVarC;
                    avdb avdbVar = (avdb) avddVar.toBuilder();
                    avdbVar.copyOnWrite();
                    ((avdd) avdbVar.instance).c = avdc.a(3);
                    avdbVar.copyOnWrite();
                    avdd avddVar2 = (avdd) avdbVar.instance;
                    evvpVar.getClass();
                    avddVar2.d = evvpVar;
                    avddVar2.b |= 1;
                    avdaVar.copyOnWrite();
                    avde avdeVar2 = (avde) avdaVar.instance;
                    avdd avddVar3 = (avdd) avdbVar.build();
                    avddVar3.getClass();
                    avdeVar2.d = avddVar3;
                    avdeVar2.b |= 1;
                    avdaVar.copyOnWrite();
                    avde avdeVar3 = (avde) avdaVar.instance;
                    evvpVar.getClass();
                    avdeVar3.e = evvpVar;
                    avdeVar3.b |= 2;
                    avdaVar.copyOnWrite();
                    avde avdeVar4 = (avde) avdaVar.instance;
                    evvpVar.getClass();
                    avdeVar4.f = evvpVar;
                    avdeVar4.b |= 4;
                    evsn evsnVarBuild = avdaVar.build();
                    evsnVarBuild.getClass();
                    return (avde) evsnVarBuild;
                }
            };
            this.c = 1;
            if (cmfoVar.d(fdapVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                obj2 = this.d;
                it = ((List) obj).iterator();
                if (it.hasNext()) {
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                DebugContactsSyncReceiver.a.p("done with the import");
                return fctx.a;
            }
            Object obj3 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            Iterator it2 = obj3;
            DebugContactsSyncReceiver debugContactsSyncReceiver2 = (DebugContactsSyncReceiver) obj2;
            ((avdm) debugContactsSyncReceiver2.f().b()).c(((avdm) debugContactsSyncReceiver2.f().b()).b((List) obj));
            it = it2;
            if (it.hasNext()) {
                bnfb bnfbVarA = bnfe.a();
                bnfbVarA.A("logImportedCount");
                bnfbVarA.v();
                bnfbVarA.n(new dqxm("COUNT(*)"), "count");
                dqqj dqqjVarP = bnfbVarA.b().p();
                try {
                    bndx bndxVar = (bndx) dqqjVarP;
                    if (bndxVar.moveToNext()) {
                        String strDe = bndxVar.de("count");
                        DebugContactsSyncReceiver.a.p("imported " + strDe + " into Bugle DB");
                    }
                    fczl.a(dqqjVarP, null);
                    cmfo cmfoVar2 = (cmfo) this.d.g().b();
                    fdap fdapVar2 = new fdap() { // from class: cwzx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj4) {
                            avde avdeVar = (avde) obj4;
                            avda avdaVar = (avda) avdeVar.toBuilder();
                            avdd avddVar = avdeVar.d;
                            if (avddVar == null) {
                                avddVar = avdd.a;
                            }
                            avdb avdbVar = (avdb) avddVar.toBuilder();
                            avdbVar.copyOnWrite();
                            ((avdd) avdbVar.instance).c = avdc.a(5);
                            avdaVar.copyOnWrite();
                            avde avdeVar2 = (avde) avdaVar.instance;
                            avdd avddVar2 = (avdd) avdbVar.build();
                            avddVar2.getClass();
                            avdeVar2.d = avddVar2;
                            avdeVar2.b |= 1;
                            evsn evsnVarBuild = avdaVar.build();
                            evsnVarBuild.getClass();
                            return (avde) evsnVarBuild;
                        }
                    };
                    this.a = null;
                    this.b = null;
                    this.c = 4;
                } finally {
                }
            } else {
                avgn avgnVar = (avgn) it.next();
                fcsu fcsuVar2 = ((DebugContactsSyncReceiver) obj2).f;
                if (fcsuVar2 == null) {
                    fdbq.c("cp2DataService");
                    fcsuVar2 = null;
                }
                avdr avdrVar = (avdr) fcsuVar2.b();
                evta evtaVar = avgnVar.b;
                evtaVar.getClass();
                this.a = obj2;
                this.b = it;
                this.c = 3;
                obj = avdrVar.i(evtaVar, this);
                it2 = it;
            }
            return fcylVar;
        }
        fctl.b(obj);
        fcsu fcsuVar3 = this.d.h;
        if (fcsuVar3 == null) {
            fdbq.c("scheduleContactsImportHandler");
            fcsuVar3 = null;
        }
        avhv avhvVar = (avhv) fcsuVar3.b();
        this.c = 2;
        obj = avhvVar.k(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cwzy(this.d, fcxyVar);
    }
}
