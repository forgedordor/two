package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.style.ClickableSpan;
import android.view.View;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class czqn extends ClickableSpan {
    final /* synthetic */ czqr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czqn(czqr czqrVar) {
        this.a = czqrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) throws IOException {
        this.a.h();
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(czqr.b(craf.c(context))));
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        try {
            eiid.o(context, intent);
        } catch (ActivityNotFoundException unused) {
            czqr.c.r("Actvity was not found for intent, ".concat(intent.toString()));
        }
    }
}
