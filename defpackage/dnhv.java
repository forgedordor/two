package defpackage;

import android.app.Activity;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnhv implements dnib {
    private static final ekrg a = ekrg.c("com/google/android/libraries/compose/draft/attachments/ManagedDraftAttachmentsController");
    private final Activity b;
    private final dnho c;
    private final fctc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnhv(Activity activity, dnho dnhoVar, final eygg eyggVar) {
        this.b = activity;
        this.c = dnhoVar;
        this.d = fctd.a(new fdae() { // from class: dnhs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return ((dnhw) eyggVar).a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean g(dltd dltdVar) {
        List listA = this.c.a();
        if ((listA instanceof Collection) && listA.isEmpty()) {
            return false;
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if (dlth.a((dltd) it.next(), dltdVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final affi i(dltd dltdVar) {
        fdap fdapVar = new fdap() { // from class: dnht
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Class cls = (Class) obj;
                cls.getClass();
                Object obj2 = this.a.a().get(cls);
                if (obj2 instanceof affi) {
                    return (affi) obj2;
                }
                return null;
            }
        };
        dltdVar.getClass();
        return (affi) fdey.f(fdey.k(new fdez(new dltg(dltdVar.getClass(), null)), fdapVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Map a() {
        return (Map) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0099 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dnhq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dltd dltdVar, dnhn dnhnVar, fcxy fcxyVar) throws Throwable {
        dnhu dnhuVar;
        boolean z;
        if (fcxyVar instanceof dnhu) {
            dnhuVar = (dnhu) fcxyVar;
            int i = dnhuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnhuVar.d = i - Integer.MIN_VALUE;
            } else {
                dnhuVar = new dnhu(this, fcxyVar);
            }
        }
        Object obj = dnhuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dnhuVar.d;
        Object obj2 = null;
        boolean z2 = true;
        if (i2 == 0) {
            fctl.b(obj);
            if (g(dltdVar)) {
                dphh.b(this.b, R.string.duplicate_upload_snackbar);
                ekrd ekrdVar = (ekrd) a.j().h("com/google/android/libraries/compose/draft/attachments/ManagedDraftAttachmentsController", "addAttachment", 56, "ManagedDraftAttachmentsController.kt");
                for (Object obj3 : this.c.a()) {
                    if (dlth.a((dltd) obj3, dltdVar)) {
                        ekrdVar.D("Skipping addition of %s, already present as %s", dltdVar, obj3);
                        return Boolean.valueOf(z2);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            affi affiVarI = i(dltdVar);
            if (affiVarI != null) {
                dnhuVar.a = dltdVar;
                dnhuVar.d = 1;
                affiVarI.a.invoke((dohq) dltdVar);
                obj = dnic.a;
                dltdVar = dltdVar;
                if (obj == fcylVar) {
                    return fcylVar;
                }
            }
            z = obj2 instanceof dnid;
            z2 = !z;
            if (!z) {
                dnho dnhoVar = this.c;
                dltdVar.getClass();
                dnhoVar.a.h(fcva.ai(dnhoVar.a(), dltdVar));
            }
            return Boolean.valueOf(z2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj4 = dnhuVar.a;
        fctl.b(obj);
        dltdVar = obj4;
        if (obj != null) {
            if (obj instanceof dnid) {
                throw null;
            }
            obj2 = obj;
        }
        z = obj2 instanceof dnid;
        z2 = !z;
        if (!z) {
        }
        return Boolean.valueOf(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnib
    public final fdvc c() {
        return this.c.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final void d() {
        for (affi affiVar : a().values()) {
        }
        this.c.a.h(fcvo.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final void e(dltd dltdVar) {
        Object obj;
        dltdVar.getClass();
        if (!g(dltdVar)) {
            ((ekrd) a.i().h("com/google/android/libraries/compose/draft/attachments/ManagedDraftAttachmentsController", "removeAttachment", 82, "ManagedDraftAttachmentsController.kt")).t("Skipping removal of %s, which wasn't added", dltdVar);
            return;
        }
        affi affiVarI = i(dltdVar);
        if (affiVarI != null) {
            dohq dohqVar = (dohq) dltdVar;
            Iterator it = affiVarI.b.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                dwsv dwsvVar = (dwsv) dwsp.a(((dwqd) next).a()).f();
                if (fdbq.f(dwsvVar != null ? dwsvVar.g() : null, dohqVar.f())) {
                    obj = next;
                    break;
                }
            }
            dwqd dwqdVar = (dwqd) obj;
            if (dwqdVar != null) {
                affiVarI.c.invoke(dwqdVar);
            }
        }
        dnho dnhoVar = this.c;
        List listA = dnhoVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listA) {
            if (!dlth.a((dltd) obj2, dltdVar)) {
                arrayList.add(obj2);
            }
        }
        dnhoVar.a.h(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final /* bridge */ /* synthetic */ void f(dltd dltdVar) {
        throw new UnsupportedOperationException("send() should be implemented by client DraftAttachmentsController and is unsupported in ManagedDraftAttachmentsController");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final /* synthetic */ boolean h() {
        throw new UnsupportedOperationException("Not used");
    }
}
