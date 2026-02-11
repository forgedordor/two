package defpackage;

import android.net.Uri;
import android.provider.CallLog;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csxx extends fcyz implements fdat {
    long a;
    Object b;
    int c;
    final /* synthetic */ csya d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csxx(csya csyaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = csyaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csxx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00fd, code lost:
    
        if (r14.e.d(r1, r13) != r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        csxx csxxVar;
        Object obj2;
        long j;
        ekqh it;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            csya csyaVar = this.d;
            this.c = 1;
            obj = csyaVar.e.c(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            j = this.a;
            obj2 = this.b;
            fctl.b(obj);
            csxxVar = this;
            it = ((ekgb) obj).iterator();
            it.getClass();
            while (it.hasNext()) {
                csxu csxuVar = (csxu) it.next();
                fdch fdchVar = (fdch) obj2;
                long j2 = fdchVar.a;
                long j3 = csxuVar.b;
                fdchVar.a = Math.max(j2, j3);
                final String str = csxuVar.a;
                bsbo bsboVarE = ParticipantsTable.e();
                bsboVarE.A("getParticipantForDestination");
                bsboVarE.h(new Function() { // from class: csxt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        bsbx bsbxVar = (bsbx) obj3;
                        bsbxVar.r(str);
                        return bsbxVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                ekgb ekgbVarZ = bsboVarE.b().z();
                ekgbVarZ.getClass();
                ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) fcva.P(ekgbVarZ);
                if (bindData != null && j3 > j) {
                    ((csyz) csxxVar.d.d.b()).a(bindData, j3);
                }
            }
            csya csyaVar2 = csxxVar.d;
            final fdch fdchVar2 = (fdch) obj2;
            fdap fdapVar = new fdap() { // from class: csxw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    csxs csxsVar = (csxs) obj3;
                    csxr csxrVar = (csxr) csxsVar.toBuilder();
                    long jMax = Math.max(fdchVar2.a, csxsVar.c);
                    csxrVar.copyOnWrite();
                    csxs csxsVar2 = (csxs) csxrVar.instance;
                    csxsVar2.b |= 1;
                    csxsVar2.c = jMax;
                    evsn evsnVarBuild = csxrVar.build();
                    evsnVarBuild.getClass();
                    return (csxs) evsnVarBuild;
                }
            };
            csxxVar.b = null;
            csxxVar.c = 3;
        }
        csxs csxsVar = (csxs) obj;
        long epochMilli = (csxsVar.b & 1) != 0 ? csxsVar.c : this.d.g.f().toEpochMilli();
        fdch fdchVar3 = new fdch();
        fdchVar3.a = epochMilli;
        csya csyaVar3 = this.d;
        this.b = fdchVar3;
        this.a = epochMilli;
        this.c = 2;
        Uri uriBuild = CallLog.Calls.CONTENT_URI.buildUpon().build();
        uriBuild.getClass();
        csxxVar = this;
        Object objE = csyaVar3.b.e(uriBuild, (String[]) fcva.g("number", "date").toArray(new String[0]), a.A(epochMilli, "date > ", " AND type = 3 AND (features & 1 != 0)"), csxv.a, csxxVar);
        if (objE != fcylVar) {
            long j4 = epochMilli;
            obj2 = fdchVar3;
            obj = objE;
            j = j4;
            it = ((ekgb) obj).iterator();
            it.getClass();
            while (it.hasNext()) {
            }
            csya csyaVar22 = csxxVar.d;
            final fdch fdchVar22 = (fdch) obj2;
            fdap fdapVar2 = new fdap() { // from class: csxw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    csxs csxsVar2 = (csxs) obj3;
                    csxr csxrVar = (csxr) csxsVar2.toBuilder();
                    long jMax = Math.max(fdchVar22.a, csxsVar2.c);
                    csxrVar.copyOnWrite();
                    csxs csxsVar22 = (csxs) csxrVar.instance;
                    csxsVar22.b |= 1;
                    csxsVar22.c = jMax;
                    evsn evsnVarBuild = csxrVar.build();
                    evsnVarBuild.getClass();
                    return (csxs) evsnVarBuild;
                }
            };
            csxxVar.b = null;
            csxxVar.c = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csxx(this.d, fcxyVar);
    }
}
