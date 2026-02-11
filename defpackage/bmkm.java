package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bmkm extends dqyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqyp
    public final /* synthetic */ dqyj a() {
        return new bmkl(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Function... functionArr) {
        bmkm[] bmkmVarArr = new bmkm[2];
        for (int i = 0; i < 2; i++) {
            Function function = functionArr[i];
            String[] strArr = bmkn.a;
            bmkmVarArr[i] = (bmkm) function.apply(new bmkm());
        }
        aq(bmkmVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(long j) {
        ap(new dqty("backup_id_map.status", 1, Long.valueOf(j)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Iterable iterable) {
        ap(new dqpm("backup_id_map.status", 3, as(iterable), true));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(long... jArr) {
        ap(new dqpm("backup_id_map.status", 3, ekjz.g(dqru.p(jArr, Long.class), new ejvr() { // from class: dqyo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return String.valueOf((Long) obj);
            }
        }), true));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(dqxe dqxeVar) {
        ap(new dqpk("backup_id_map.table_name", 1, dqxeVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str) {
        ap(new dqpj("backup_id_map.table_name", 1, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        ap(new dqpn("backup_id_map.table_name", 5));
    }
}
