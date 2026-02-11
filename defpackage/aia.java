package defpackage;

import android.content.Context;
import android.os.Build;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class aia {
    public final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aia(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str) {
        int i = 33;
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        switch (str) {
            case "SEARCH_AND_CLICK_ACCUMULATOR":
                return a("JOIN_SPEC_AND_QUALIFIED_ID");
            case "ADD_PERMISSIONS_AND_GET_VISIBILITY":
            case "GLOBAL_SEARCH_SESSION_GET_SCHEMA":
            case "GLOBAL_SEARCH_SESSION_GET_BY_ID":
            case "GLOBAL_SEARCH_SESSION_REGISTER_OBSERVER_CALLBACK":
            case "SEARCH_RESULT_MATCH_INFO_SUBMATCH":
                break;
            case "JOIN_SPEC_AND_QUALIFIED_ID":
            case "LIST_FILTER_QUERY_LANGUAGE":
            case "NUMERIC_SEARCH":
            case "SEARCH_SPEC_ADVANCED_RANKING_EXPRESSION":
            case "SEARCH_SPEC_PROPERTY_WEIGHTS":
            case "SEARCH_SUGGESTION":
            case "TOKENIZER_TYPE_RFC822":
            case "VERBATIM_SEARCH":
            case "SET_SCHEMA_CIRCULAR_REFERENCES":
                i = 34;
                break;
            case "SEARCH_SPEC_GROUPING_TYPE_PER_SCHEMA":
            case "SCHEMA_ADD_PARENT_TYPE":
            case "SCHEMA_ADD_INDEXABLE_NESTED_PROPERTIES":
            case "SEARCH_SPEC_ADD_FILTER_PROPERTIES":
            case "LIST_FILTER_HAS_PROPERTY_FUNCTION":
            case "SEARCH_SPEC_SET_SEARCH_SOURCE_LOG_TAG":
            case "SET_SCHEMA_REQUEST_SET_PUBLICLY_VISIBLE":
            case "SET_SCHEMA_REQUEST_ADD_SCHEMA_TYPE_VISIBLE_TO_CONFIG":
            case "ENTERPRISE_GLOBAL_SEARCH_SESSION":
                i = 35;
                break;
            case "SEARCH_SPEC_RANKING_FUNCTION_MAX_MIN_OR_DEFAULT":
            case "SEARCH_SPEC_RANKING_FUNCTION_FILTER_BY_RANGE":
                return Build.VERSION.SDK_INT >= 35 || ajk.a(this.a) >= 350700000;
            case "INDEXER_MOBILE_APPLICATIONS":
                return ajk.b() || ajk.a(this.a) >= 351112060;
            case "SCHEMA_EMBEDDING_PROPERTY_CONFIG":
            case "SEARCH_SPEC_ADD_INFORMATIONAL_RANKING_EXPRESSIONS":
            case "SEARCH_RESULT_PARENT_TYPES":
                return ajk.b();
            case "SCHEMA_EMBEDDING_QUANTIZATION":
            case "SEARCH_SPEC_SEARCH_STRING_PARAMETERS":
            case "SEARCH_SPEC_ADD_FILTER_DOCUMENT_IDS":
            case "LIST_FILTER_MATCH_SCORE_EXPRESSION_FUNCTION":
            case "SCHEMA_SCORABLE_PROPERTY_CONFIG":
            case "SCHEMA_SET_DESCRIPTION":
            case "SCHEMA_STRING_PROPERTY_CONFIG_DELETE_PROPAGATION_TYPE_PROPAGATE_FROM":
            case "SEARCH_EMBEDDING_MATCH_INFO":
            default:
                return false;
        }
        return Build.VERSION.SDK_INT >= i;
    }
}
