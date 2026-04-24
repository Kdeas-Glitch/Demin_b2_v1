package com.example.deminke_02_01

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar
import android.content.SharedPreferences
import kotlin.math.log


class MainFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }
    lateinit var login : EditText
    lateinit var passwrod : EditText
    lateinit var button: Button
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        login=view.findViewById(R.id.login);
        passwrod=view.findViewById(R.id.password)
        button = view.findViewById(R.id.buttonmainfrag)
        button.setOnClickListener {
Click();
        }
    }

    fun Click(){
        if(login.text.toString()==""){
            Snackbar.make(requireView(),"Введите логин",Snackbar.LENGTH_LONG).show();
            return;
        }
        if(passwrod.text.toString()==""){
            Snackbar.make(requireView(),"Введите пароль",Snackbar.LENGTH_LONG).show();
            return;
        }

        val sp =context?.getSharedPreferences("key", Context.MODE_PRIVATE)
        if(!sp?.contains("login").toString().toBoolean()){
            sp?.edit()?.putString("login",login.text.toString())?.apply()
            sp?.edit()?.putString("password",passwrod.text.toString())?.apply()
        }
        else{
            if(!(sp?.getString("login","")== login.text.toString()&&sp?.getString("password","")== passwrod.text.toString())){
                Snackbar.make(requireView(),"Неправильный логин или пароль",Snackbar.LENGTH_LONG).show();
                return;
            }
        }

        var frag = SecondFragment();
        parentFragmentManager.beginTransaction()
            .replace(R.id.frame_container,frag)
            .addToBackStack(null)
            .commit()

    }
}