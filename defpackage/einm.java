package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class einm {
    public final eigp a;
    public View b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public einm(eigp eigpVar) {
        this.a = eigpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String c(String str, View view) {
        String simpleName = (String) view.getTag(R.id.tiktok_event_internal_trace);
        if (simpleName == null) {
            simpleName = view.getClass().getSimpleName();
        }
        return a.q(simpleName, str, " ");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(View view, String str) {
        view.setTag(R.id.tiktok_event_internal_trace, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void a(View view, final View.OnClickListener onClickListener) {
        final ejvr ejvrVar = new ejvr() { // from class: eing
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return eiey.a;
            }
        };
        view.setOnClickListener(new View.OnClickListener() { // from class: einl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                View.OnClickListener onClickListener2 = onClickListener;
                if (!eidq.a(view2)) {
                    return;
                }
                ejvr ejvrVar2 = ejvrVar;
                einm einmVar = this.a;
                eieh eiehVarF = einmVar.a.f("com/google/apps/tiktok/ui/event/Events", "onClick", 108, einm.c("Clicked", view2), (eiez) ejvrVar2.apply(view2));
                try {
                    onClickListener2.onClick(view2);
                    eiehVarF.close();
                } finally {
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(View view, final einb einbVar) {
        a(view, new View.OnClickListener() { // from class: eini
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                einf.g(einbVar, view2);
            }
        });
    }
}
