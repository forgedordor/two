package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.debug.DebugGServiceKeysFragment;
import com.google.android.apps.messaging.ui.debug.DebugGServiceKeysItemView;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxau extends BaseAdapter implements cxay {
    public ekgb a;
    public final cqpz b;
    public final Map c;
    public final eotm d;
    public final Consumer e;
    private final LayoutInflater f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxau(cqpz cqpzVar, eotm eotmVar, Consumer consumer, Context context) {
        this.f = LayoutInflater.from(context);
        this.a = DebugGServiceKeysFragment.a(eotmVar);
        this.b = cqpzVar;
        this.d = eotmVar;
        this.e = consumer;
        this.c = cqpzVar.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cxay
    public final void a(final String str, final String str2, final String str3) {
        DebugGServiceKeysFragment.b(str).ifPresentOrElse(new Consumer() { // from class: cxaq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                String str4 = str3;
                cxau cxauVar = this.a;
                eotm eotmVar = cxauVar.d;
                String str5 = (String) obj;
                boolean z = Boolean.parseBoolean(str4);
                eotmVar.c(str5, z == eotmVar.d(str5) ? Optional.empty() : Optional.of(Boolean.valueOf(z)));
                cxauVar.e.z(eotmVar.a());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, new Runnable() { // from class: cxar
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                String str4 = str;
                String str5 = str2;
                Bundle bundle = cqqf.c;
                String str6 = str3;
                if (bundle == null) {
                    cqqf.c = new Bundle();
                }
                try {
                    if ("int".equals(str5)) {
                        cqqf.c.putInt(str4, Integer.parseInt(str6));
                        return;
                    }
                    if (ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LONG.equals(str5)) {
                        cqqf.c.putLong(str4, Long.parseLong(str6));
                        return;
                    }
                    if ("float".equals(str5)) {
                        cqqf.c.putFloat(str4, Float.parseFloat(str6));
                        return;
                    }
                    if ("bool".equals(str5)) {
                        cqqf.c.putBoolean(str4, Boolean.parseBoolean(str6));
                    } else {
                        if ("string".equals(str5)) {
                            cqqf.c.putString(str4, str6);
                            return;
                        }
                        throw new IllegalStateException("Invalid key type " + str5 + ", possibly calling parameters in wrong order?");
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalStateException("GService keys values: invalid " + str4 + "," + str6 + "," + str5, e);
                }
            }
        });
        notifyDataSetChanged();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final int getCount() {
        return this.a.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.a.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        final DebugGServiceKeysItemView debugGServiceKeysItemView = view instanceof DebugGServiceKeysItemView ? (DebugGServiceKeysItemView) view : (DebugGServiceKeysItemView) this.f.inflate(R.layout.debug_gservicekeys_item_view, viewGroup, false);
        final String str = (String) this.a.get(i);
        DebugGServiceKeysFragment.b(str).ifPresentOrElse(new Consumer() { // from class: cxas
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cxau cxauVar = this.a;
                eotm eotmVar = cxauVar.d;
                String str2 = (String) obj;
                boolean zD = eotmVar.d(str2);
                boolean zBooleanValue = ((Boolean) eotmVar.b(str2).orElse(Boolean.valueOf(zD))).booleanValue();
                String strValueOf = String.valueOf(zBooleanValue);
                boolean z = zBooleanValue != zD;
                debugGServiceKeysItemView.a(str, "bool", strValueOf, z, cxauVar);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, new Runnable() { // from class: cxat
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00d5  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ekgp ekgpVar;
                Object objValueOf;
                String str2 = str;
                String strB = cqqf.b(str2);
                strB.getClass();
                String strB2 = cqqf.b(str2);
                if (strB2 == null) {
                    throw new IllegalArgumentException("Unknown key: ".concat(String.valueOf(str2)));
                }
                char c = 0;
                if (cqqf.b != null) {
                    ekgpVar = cqqf.b;
                } else {
                    ekgi ekgiVar = new ekgi();
                    ekgiVar.i("bugle_gservices_working", true);
                    ekgiVar.i("bugle_logsaver", false);
                    ekgiVar.i("bugle_max_resend_delay_in_millis", Long.valueOf(cqqf.a));
                    ekgiVar.i("bugle_mms_attachment_limit", 10);
                    ekgiVar.i("bugle_rcs_attachment_limit", 10);
                    ekgiVar.i("bugle_refresh_notification_backoff_duration_in_millis", 100L);
                    ekgiVar.i("bugle_enable_analytics", true);
                    ekgiVar.i("bugle_persistent_logsaver_rotation_set_size", 8);
                    ekgiVar.i("bugle_persistent_logsaver_file_limit", 262144);
                    ekgiVar.i("bugle_min_phone_number_length_to_format", 7);
                    ekgiVar.i("bugle_testing_simulation_session_id", "");
                    ekgiVar.i("device_country", "unknown");
                    cqqf.b = ekgiVar.c();
                    ekgpVar = cqqf.b;
                }
                Object obj = ekgpVar.get(str2);
                if (obj == null) {
                    throw new IllegalStateException("No default for key: ".concat(String.valueOf(str2)));
                }
                cxau cxauVar = this.a;
                switch (strB2.hashCode()) {
                    case -891985903:
                        if (!strB2.equals("string")) {
                            c = 65535;
                            break;
                        } else {
                            c = 1;
                            break;
                        }
                    case 104431:
                        if (strB2.equals("int")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 3029738:
                        if (!strB2.equals("bool")) {
                        }
                        break;
                    case 3327612:
                        if (strB2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LONG)) {
                            c = 3;
                            break;
                        }
                        break;
                    case 97526364:
                        if (strB2.equals("float")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                cqpz cqpzVar = cxauVar.b;
                if (c == 0) {
                    objValueOf = Boolean.valueOf(cqpzVar.i(str2, ((Boolean) obj).booleanValue()));
                } else if (c == 1) {
                    objValueOf = cqpzVar.e(str2, (String) obj);
                } else if (c == 2) {
                    objValueOf = Integer.valueOf(cqpzVar.b(str2, ((Integer) obj).intValue()));
                } else if (c == 3) {
                    objValueOf = Long.valueOf(cqpzVar.c(str2, ((Long) obj).longValue()));
                } else {
                    if (c != 4) {
                        throw new IllegalStateException(a.n(str2, strB2, "Unexpected keytype: ", " key: "));
                    }
                    objValueOf = Float.valueOf(cqpzVar.a(str2, ((Float) obj).floatValue()));
                }
                debugGServiceKeysItemView.a(str2, strB, String.valueOf(objValueOf), cxauVar.c.containsKey(str2), cxauVar);
            }
        });
        return debugGServiceKeysItemView;
    }
}
