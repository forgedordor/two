package defpackage;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.RemoteActionCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class euln extends eulr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public euln(euls eulsVar) {
        super(eulsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(TextView textView, eukb eukbVar) {
        int i;
        eunn eunnVar;
        TextView textView2;
        List list;
        int i2;
        int i3;
        int i4;
        int i5;
        Object obj;
        Resources resourcesForApplication;
        ApplicationInfo applicationInfo;
        int identifier;
        SpannableString spannableStringValueOf = SpannableString.valueOf(textView.getText());
        int spanStart = spannableStringValueOf.getSpanStart(this);
        int spanEnd = spannableStringValueOf.getSpanEnd(this);
        eunn eunnVar2 = (eunn) eunn.a.get();
        if (eunnVar2 == null) {
            eunn.a = new WeakReference(new eunn(textView));
        } else if (eunnVar2.b != textView) {
            eunn.c("New textView. Dismissing previous toolbar.");
            eunn.b(eunnVar2.d);
            eunn.a = new WeakReference(new eunn(textView));
        }
        eunn eunnVar3 = (eunn) eunn.a.get();
        ejwl.w(spanStart, spanEnd, ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME);
        TextView textView3 = eunnVar3.b;
        CharSequence text = textView3.getText();
        if (text == null || spanEnd > text.length()) {
            Log.d("ToolbarController", "Cannot show link toolbar. Invalid text indices");
            return;
        }
        List list2 = eukbVar.b;
        eunn.c("About to show new toolbar state. Dismissing old state");
        eunn.b(eunnVar3.d);
        final eunk eunkVar = eunnVar3.e;
        ekfw ekfwVar = new ekfw();
        int size = list2.size();
        int i6 = 0;
        while (i6 < size) {
            final RemoteActionCompat remoteActionCompat = (RemoteActionCompat) list2.get(i6);
            euna eunaVarJ = eunc.j();
            eunaVarJ.b(R.id.smartAction);
            if (i6 == 0) {
                i6 = R.id.smartAction;
                i = 0;
            } else {
                i = i6;
            }
            eunaVarJ.c(i6);
            eunaVarJ.d(i == 0 ? 0 : i + 50);
            eunaVarJ.f(remoteActionCompat.b);
            eulz eulzVar = (eulz) eunaVarJ;
            eulzVar.b = new eunb() { // from class: eune
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eunb
                public final void a() throws PendingIntent.CanceledException {
                    eunn.g(remoteActionCompat);
                }
            };
            if (remoteActionCompat.f) {
                IconCompat iconCompat = remoteActionCompat.a;
                Context context = textView3.getContext();
                if (iconCompat.b != 2 || (obj = iconCompat.c) == null) {
                    eunnVar = eunnVar3;
                    textView2 = textView3;
                    list = list2;
                    i2 = size;
                    i3 = spanStart;
                    i4 = spanEnd;
                    i5 = i;
                    eulzVar.a = kzt.c(iconCompat, context).loadDrawable(context);
                } else {
                    String str = (String) obj;
                    if (str.contains(":")) {
                        list = list2;
                        i2 = size;
                        String str2 = str.split(":", -1)[1];
                        i5 = i;
                        i3 = spanStart;
                        String str3 = str2.split("/", -1)[0];
                        String str4 = str2.split("/", -1)[1];
                        String str5 = str.split(":", -1)[0];
                        if ("0_resource_name_obfuscated".equals(str4)) {
                            Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                            eunnVar = eunnVar3;
                            textView2 = textView3;
                            i4 = spanEnd;
                        } else {
                            i4 = spanEnd;
                            String strJ = iconCompat.j();
                            if ("android".equals(strJ)) {
                                resourcesForApplication = Resources.getSystem();
                                eunnVar = eunnVar3;
                            } else {
                                PackageManager packageManager = context.getPackageManager();
                                eunnVar = eunnVar3;
                                try {
                                    applicationInfo = packageManager.getApplicationInfo(strJ, 8192);
                                } catch (PackageManager.NameNotFoundException e) {
                                    textView2 = textView3;
                                    Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", strJ), e);
                                }
                                if (applicationInfo != null) {
                                    resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                                } else {
                                    textView2 = textView3;
                                    resourcesForApplication = null;
                                    identifier = resourcesForApplication.getIdentifier(str4, str3, str5);
                                    if (iconCompat.f != identifier) {
                                        Log.i("IconCompat", a.n(str, strJ, "Id has changed for ", " "));
                                        iconCompat.f = identifier;
                                    }
                                }
                            }
                            textView2 = textView3;
                            identifier = resourcesForApplication.getIdentifier(str4, str3, str5);
                            if (iconCompat.f != identifier) {
                            }
                        }
                    }
                    eulzVar.a = kzt.c(iconCompat, context).loadDrawable(context);
                }
            } else {
                eunnVar = eunnVar3;
                textView2 = textView3;
                list = list2;
                i2 = size;
                i3 = spanStart;
                i4 = spanEnd;
                i5 = i;
            }
            eulzVar.c = remoteActionCompat.c;
            eunaVarJ.e(i5 == 0 ? 2 : 0);
            ekfwVar.h(eunaVarJ.a());
            i6 = i5 + 1;
            list2 = list;
            size = i2;
            spanEnd = i4;
            spanStart = i3;
            eunnVar3 = eunnVar;
            textView3 = textView2;
        }
        eunn eunnVar4 = eunnVar3;
        final TextView textView4 = textView3;
        int i7 = spanStart;
        int i8 = spanEnd;
        euna eunaVarJ2 = eunc.j();
        eunaVarJ2.b(0);
        eunaVarJ2.c(android.R.id.copy);
        eunaVarJ2.d(1);
        eunaVarJ2.f(textView4.getContext().getString(android.R.string.copy));
        ((eulz) eunaVarJ2).b = new eunb() { // from class: eunf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eunb
            public final void a() {
                WeakReference weakReference = eunn.a;
                TextView textView5 = textView4;
                ClipboardManager clipboardManager = (ClipboardManager) textView5.getContext().getSystemService(ClipboardManager.class);
                String strA = eunn.a(textView5, eunkVar);
                if (clipboardManager == null || TextUtils.isEmpty(strA)) {
                    return;
                }
                try {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText(null, strA));
                } catch (Throwable th) {
                    Log.d("ToolbarController", "Error copying text: ".concat(String.valueOf(th.getMessage())));
                }
            }
        };
        eunaVarJ2.e(2);
        ekfwVar.h(eunaVarJ2.a());
        euna eunaVarJ3 = eunc.j();
        eunaVarJ3.b(0);
        eunaVarJ3.c(android.R.id.shareText);
        eunaVarJ3.d(2);
        eunaVarJ3.f(textView4.getContext().getString(R.string.abc_share));
        ((eulz) eunaVarJ3).b = new eunb() { // from class: eung
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eunb
            public final void a() {
                TextView textView5 = textView4;
                String strA = eunn.a(textView5, eunkVar);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", strA);
                textView5.getContext().startActivity(Intent.createChooser(intent, null));
            }
        };
        eunaVarJ3.e(1);
        ekfwVar.h(eunaVarJ3.a());
        ekgb ekgbVarG = ekfwVar.g();
        TextView textView5 = eunnVar4.b;
        if (!eunn.f(textView5, true) || ekgbVarG.isEmpty()) {
            return;
        }
        eund eundVar = eunnVar4.d;
        eumz eumzVar = (eumz) eundVar;
        eumzVar.a.c.setOnDismissListener(new eunl(textView5, new eunm(eundVar, textView5, i7, i8), new euni(eundVar, textView5.getCustomSelectionActionModeCallback(), false), new euni(eundVar, textView5.getCustomInsertionActionModeCallback(), true)));
        eunk eunkVar2 = eunnVar4.e;
        CharSequence text2 = textView5.getText();
        if (text2 instanceof Spannable) {
            eunn.d(textView5);
            textView5.postDelayed(new eunh(textView5, text2.toString(), eundVar, text2, eunkVar2, i7, i8), 80L);
        }
        Rect rect = eunnVar4.c;
        eunn.e(rect, textView5, i7, i8);
        eundVar.e(rect);
        ekgbVarG.getClass();
        ArrayList arrayList = new ArrayList(ekgbVarG);
        Collections.sort(arrayList, eumzVar.f);
        eumzVar.c = ekgb.n(arrayList);
        eumzVar.f();
        eumzVar.b.addOnLayoutChangeListener(eumzVar.e);
        eumzVar.d();
        eunn.c("Showing toolbar");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            CharSequence text = textView.getText();
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                int spanStart = spanned.getSpanStart(this);
                int spanEnd = spanned.getSpanEnd(this);
                if (spanStart < 0 || spanStart >= spanEnd || spanEnd > text.length()) {
                    Log.d("TextLinks", "Cannot show link toolbar. Invalid text indices");
                    return;
                }
                ejwl.a(text != null);
                ejwl.a(true);
                ejwl.a(spanEnd <= text.length());
                ejwl.a(true);
                LocaleList textLocales = textView.getTextLocales();
                String lowerCase = null;
                lah lahVarD = textLocales == null ? null : lah.d(textLocales);
                try {
                    Uri uri = Uri.parse(text.subSequence(spanStart, spanEnd).toString());
                    String scheme = uri.getScheme();
                    if (scheme != null) {
                        lowerCase = scheme.toLowerCase(Locale.ROOT);
                    }
                    if (lowerCase != null && !scheme.equals(lowerCase)) {
                        String string = uri.buildUpon().scheme(lowerCase).build().toString();
                        if (string.length() == spanEnd - spanStart) {
                            text = new SpannableString(new SpannableStringBuilder(text).replace(spanStart, spanEnd, (CharSequence) string));
                        }
                    }
                } catch (Exception e) {
                    Log.e("TextClassification", "Error fixing uri scheme", e);
                }
                eult.a.execute(new eulm(textView, this, new euka(text, spanStart, spanEnd, lahVarD), spanned));
            }
        }
    }
}
