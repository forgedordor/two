package defpackage;

import android.text.TextUtils;
import com.google.android.ims.provisioning.config.ImsConfiguration;
import com.google.android.rcs.client.messaging.AddUserToGroupRequest;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfqe extends eyix {
    private final eyir b;
    private final eyir c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfqe(eyik eyikVar, eyik eyikVar2, eyir eyirVar, eyir eyirVar2) {
        super(eyikVar2, new eyji(dfqe.class), eyikVar);
        this.b = eyje.c(eyirVar);
        this.c = eyje.c(eyirVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c8  */
    @Override // defpackage.eyix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ ListenableFuture b(Object obj) {
        String str;
        List list = (List) obj;
        AddUserToGroupRequest addUserToGroupRequest = (AddUserToGroupRequest) list.get(0);
        dfvw dfvwVar = (dfvw) list.get(1);
        if (!dfvwVar.d().isPresent()) {
            efcb efcbVar = new efcb();
            efcbVar.c(dfwf.b(dfvwVar));
            efcbVar.b(addUserToGroupRequest.b());
            return eork.i(efcbVar.a());
        }
        Object obj2 = dfvwVar.d().get();
        dfqd dfqdVar = new dfqd(addUserToGroupRequest.b());
        List listSingletonList = Collections.singletonList(addUserToGroupRequest.c().a());
        dgwe dgweVar = (dgwe) obj2;
        final ImsConfiguration imsConfigurationU = dgweVar.u();
        final dgzn dgznVar = (dgzn) obj2;
        String strL = dhjv.l(dgznVar.I, imsConfigurationU, dgznVar.m);
        List list2 = (List) Collection.EL.stream(listSingletonList).map(new Function() { // from class: dgze
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                return dhjv.l((String) obj3, imsConfigurationU, dgznVar.m);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList());
        dgvm dgvmVar = null;
        try {
            dgvm dgvmVar2 = new dgvm(((dgwe) obj2).i, ((dgzn) obj2).j, strL, ekgb.n(list2), ((dgwe) obj2).aj() ? ((dgwe) obj2).l : null, ((dgzn) obj2).A, ((dgwe) obj2).ai(), false);
            dgvmVar2.e = dgweVar.al();
            dgvmVar2.b(new dgzk(dgznVar, strL));
            String str2 = dgznVar.y;
            if (str2 != null) {
                dgvmVar2.g = str2;
            }
            if (dgweVar.ai()) {
                String str3 = dgznVar.z;
                if (str3 == null) {
                    dhja.h(dgzn.B, "While adding participant, cannot find the Conversation-ID", new Object[0]);
                } else {
                    dgvmVar2.h = str3;
                    str = dgweVar.q;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    dgvmVar2.f = dgznVar.bh();
                    dgvmVar2.g();
                    dgvmVar = dgvmVar2;
                }
            } else {
                str = dgweVar.q;
                if (!TextUtils.isEmpty(str)) {
                    dgvmVar2.i = str;
                }
                dgvmVar2.f = dgznVar.bh();
                dgvmVar2.g();
                dgvmVar = dgvmVar2;
            }
        } catch (ebmn e) {
            dhja.h(dgzn.B, "While adding participant, cannot create ImsReference. %s", e.getMessage());
        }
        if (dgvmVar == null) {
            return dfqdVar;
        }
        dgvmVar.b(dfqdVar);
        return dfqdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyix
    protected final ListenableFuture c() {
        return eork.f(this.b.d(), this.c.d());
    }
}
