package com.example.deminke_02_01

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import com.google.android.material.snackbar.Snackbar
import android.content.Context
import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import androidx.lifecycle.VIEW_MODEL_STORE_OWNER_KEY


private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class SecondFragment : Fragment() {

    lateinit var spin : Spinner
    lateinit var data : EditText;
    lateinit var button: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        data = view.findViewById(R.id.dataforount)
        spin = view.findViewById(R.id.spinner)
        button = view.findViewById(R.id.countbutton)
        var items = listOf("круг","треугольник");
        spin.adapter=ArrayAdapter(requireContext(),android.R.layout.simple_spinner_dropdown_item,items)

        button.setOnClickListener {
            onClick()
        }
    }

    fun onClick(){
        var sum = 0.0
        if(data.text==null){
            Snackbar.make(requireView(),"Введите данные",Snackbar.LENGTH_LONG);
            return;
        }
        else{
            if(data.text.toString().toDouble()>0){
                if(spin.selectedItem.toString()=="круг"){
                    sum=data.text.toString().toDouble()/6.14;
                }
                else{
                    sum=data.text.toString().toDouble()*3;
                }
            }
            else{
                Snackbar.make(requireView(),"Должна быть правильные значения",Snackbar.LENGTH_LONG);
                return;
            }
        }
        val sp =context?.getSharedPreferences("key", Context.MODE_PRIVATE)
        sp?.edit()?.putString("data",data.text.toString())?.apply()
        sp?.edit()?.putString("type",spin.selectedItem.toString())?.apply()
        val third = FierdFragment();
        parentFragmentManager.beginTransaction()
            .replace(R.id.frame_container,third)
            .addToBackStack(null)
            .commit()

    }
}