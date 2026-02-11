package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.chat.smartmessaging.smartreply.android.models.mediapipe.TextClassifier;
import j$.util.Optional;
import java.io.File;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejmy implements ejmp {
    private int a;
    private TextClassifier b;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080 A[Catch: Exception -> 0x0096, TRY_LEAVE, TryCatch #1 {Exception -> 0x0096, blocks: (B:9:0x0018, B:11:0x0028, B:13:0x0055, B:14:0x005b, B:16:0x0061, B:17:0x0072, B:18:0x0080), top: B:34:0x0018, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ejmy(Context context, ejin ejinVar, ejly ejlyVar) {
        File file;
        this.a = ejinVar.d;
        this.c = ejinVar.e;
        try {
            ejha ejhaVar = ejinVar.c;
            ejhaVar = ejhaVar == null ? ejha.a : ejhaVar;
            int i = ejhaVar.b;
            if ((i & 1) != 0) {
                try {
                    if (((Optional) ejlyVar.d(ejhaVar).get()).isPresent()) {
                        List<String> pathSegments = Uri.parse((String) ((Optional) ejlyVar.d(ejhaVar).get()).get()).getPathSegments();
                        if (context.getFilesDir().getAbsolutePath().endsWith(pathSegments.get(0))) {
                            StringBuilder sb = new StringBuilder();
                            for (int i2 = 1; i2 < pathSegments.size(); i2++) {
                                sb.append(pathSegments.get(i2));
                                sb.append(File.separator);
                            }
                            file = new File(context.getFilesDir(), sb.toString());
                        } else {
                            file = new File(Uri.parse(ejlyVar.i(ejhaVar).a()).toString());
                        }
                    }
                } catch (Exception unused) {
                    if ((ejhaVar.b & 2) != 0) {
                        file = new File(ejhaVar.d);
                    }
                }
            } else {
                file = (i & 2) != 0 ? new File(ejhaVar.d) : null;
            }
            if (file != null) {
                this.b = TextClassifier.a(context, file);
            }
        } catch (Exception unused2) {
            this.b = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejmp
    public final ekgb a(ezdx ezdxVar, String str, ejqq ejqqVar) {
        if (ezdxVar == null) {
            int i = ekgb.d;
            return ekoe.a;
        }
        if (this.b == null) {
            int i2 = ekgb.d;
            return ekoe.a;
        }
        int i3 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        int i4 = this.a;
        if (i4 > 0) {
            int size = ezdxVar.b.size();
            ezdw ezdwVar = (ezdw) ezdxVar.toBuilder();
            ezdwVar.copyOnWrite();
            ((ezdx) ezdwVar.instance).b = ezdx.emptyProtobufList();
            ezdwVar.a(ezdxVar.b.subList(Math.max(size - i4, 0), size));
            ezdxVar = (ezdx) ezdwVar.build();
        }
        evtg<ezdv> evtgVar = ezdxVar.b;
        if (!evtgVar.isEmpty()) {
            ezdv ezdvVar = (ezdv) ekis.j(evtgVar);
            if (!(ezdvVar.b == 30 ? (String) ezdvVar.c : "").isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (ezdv ezdvVar2 : evtgVar) {
                    String str2 = ezdvVar2.d;
                    String str3 = ezdvVar2.b == 30 ? (String) ezdvVar2.c : "";
                    if (this.c) {
                        if (str2.equalsIgnoreCase(str)) {
                            sb.append("[user]: ");
                        } else {
                            sb.append("[remote]: ");
                        }
                    }
                    sb.append(str3);
                    sb.append("\n");
                }
                ejne ejneVarB = this.b.b(sb.toString());
                ejneVarB.b();
                if (!((euyf) ejneVarB.b()).a.isEmpty()) {
                    for (euyj euyjVar : ((euyf) ejneVarB.b()).a) {
                        if (!euyjVar.c().isEmpty()) {
                            for (euyh euyhVar : euyjVar.c()) {
                                ejmn ejmnVarF = ejmo.f();
                                ejmnVarF.c(euyhVar.c());
                                ejmnVarF.d(euyhVar.a());
                                ejmnVarF.e(ezal.MEDIAPIPE_TEXT_CLASSIFIER);
                                ekfwVar.h(ejmnVarF.a());
                            }
                        }
                    }
                }
                return ekfwVar.g();
            }
        }
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejmp
    public final void b() {
        TextClassifier textClassifier = this.b;
        if (textClassifier != null) {
            textClassifier.close();
            this.b = null;
        }
    }
}
