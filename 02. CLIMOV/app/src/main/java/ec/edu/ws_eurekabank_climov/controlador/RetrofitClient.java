package ec.edu.ws_eurekabank_climov.controlador;

import ec.edu.ws_eurekabank_climov.modelo.Config;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

public class RetrofitClient {
    private static final String BASE_URL = Config.BASE_URL;
    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(ScalarsConverterFactory.create()) // Para texto plano
                    .addConverterFactory(GsonConverterFactory.create()) // Para JSON si es necesario en otros endpoints
                    .build();
        }
        return retrofit;
    }
}
