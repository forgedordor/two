package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpfk extends fdcy {
    final /* synthetic */ dpfq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpfk(Object obj, dpfq dpfqVar) {
        super(obj);
        this.a = dpfqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final void a(fdeh fdehVar, Object obj, Object obj2) {
        final fad fadVar = (fad) obj2;
        fadVar.getClass();
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: dpeh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0052 A[RETURN] */
            @Override // android.widget.TextView.OnEditorActionListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                fctc fctcVarA = fctd.a(new fdae() { // from class: dpeg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return new dpen();
                    }
                });
                fad fadVar2 = fadVar;
                fctx fctxVar = null;
                switch (i) {
                    case 2:
                    case 7:
                        return false;
                    case 3:
                        fdap fdapVar = fadVar2.d;
                        if (fdapVar != null) {
                            fdapVar.invoke(dpeo.a(fctcVarA));
                            fctxVar = fctx.a;
                        }
                        if (fctxVar != null) {
                            return true;
                        }
                        break;
                    case 4:
                        fdap fdapVar2 = fadVar2.e;
                        if (fdapVar2 != null) {
                            fdapVar2.invoke(dpeo.a(fctcVarA));
                            fctxVar = fctx.a;
                        }
                        if (fctxVar != null) {
                            return true;
                        }
                        break;
                    case 5:
                        fdap fdapVar3 = fadVar2.c;
                        if (fdapVar3 != null) {
                            fdapVar3.invoke(dpeo.a(fctcVarA));
                            fctxVar = fctx.a;
                        }
                        if (fctxVar != null) {
                            return true;
                        }
                        break;
                    case 6:
                        fdap fdapVar4 = fadVar2.b;
                        if (fdapVar4 != null) {
                            fdapVar4.invoke(dpeo.a(fctcVarA));
                            fctxVar = fctx.a;
                        }
                        if (fctxVar != null) {
                            return true;
                        }
                        break;
                    default:
                        return false;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final boolean b(Object obj, Object obj2) {
        return !fdbq.f(obj, obj2);
    }
}
